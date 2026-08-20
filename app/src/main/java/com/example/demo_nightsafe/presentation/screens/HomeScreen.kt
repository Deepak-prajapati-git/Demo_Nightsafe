package com.example.demo_nightsafe.presentation.screens

import android.Manifest
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.demo_nightsafe.R
import com.example.demo_nightsafe.navigation.Screen
import com.example.demo_nightsafe.presentation.viewmodel.HomeViewModel
import com.example.demo_nightsafe.ui.theme.SoftGold
import com.google.android.libraries.places.api.model.Place
import org.osmdroid.tileprovider.tilesource.XYTileSource
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val currentLocation by viewModel.currentLocation.collectAsState()
    val nearbyPlaces by viewModel.nearbyPlaces.collectAsState()
    val scope = rememberCoroutineScope()

    val cartoDbDark = remember {
        XYTileSource(
            "CartoDB_DarkMatter",
            1, 19, 256, ".png",
            arrayOf(
                "https://a.basemaps.cartocdn.com/dark_all/",
                "https://b.basemaps.cartocdn.com/dark_all/",
                "https://c.basemaps.cartocdn.com/dark_all/"
            ),
            "© OpenStreetMap contributors, © CARTO"
        )
    }

    val mapView = remember { 
        MapView(context).apply {
            setTileSource(cartoDbDark)
            setMultiTouchControls(true)
            zoomController.setVisibility(org.osmdroid.views.CustomZoomButtonsController.Visibility.NEVER)
            isTilesScaledToDpi = true
            setBackgroundColor(android.graphics.Color.parseColor("#060606"))
        }
    }
    
    val locationOverlay = remember { MyLocationNewOverlay(GpsMyLocationProvider(context), mapView) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true) {
            viewModel.fetchCurrentLocation()
            locationOverlay.enableMyLocation()
        }
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
        )
        
        mapView.controller.setZoom(15.0)
        val startPoint = GeoPoint(18.7481, 73.4072)
        mapView.controller.setCenter(startPoint)
        
        locationOverlay.enableMyLocation()
        locationOverlay.enableFollowLocation()
        mapView.overlays.add(locationOverlay)
    }

    LaunchedEffect(currentLocation) {
        currentLocation?.let {
            val geoPoint = GeoPoint(it.latitude, it.longitude)
            mapView.controller.animateTo(geoPoint)
        }
    }

    LaunchedEffect(nearbyPlaces) {
        mapView.overlays.removeAll { it is Marker }
        nearbyPlaces.forEach { place ->
            place.latLng?.let { latLng ->
                val marker = Marker(mapView)
                marker.position = GeoPoint(latLng.latitude, latLng.longitude)
                
                // CREATE CUSTOM LOGO + NAME DRAWABLE
                marker.icon = createLabeledMarkerIcon(context, place)
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                
                mapView.overlays.add(marker)
            }
        }
        mapView.invalidate()
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF060606))) {
        AndroidView(factory = { mapView }, modifier = Modifier.fillMaxSize())

        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = { navController.navigate(Screen.Search.route) },
                    modifier = Modifier.weight(1f).height(56.dp),
                    color = Color(0xFF1A1A1A).copy(alpha = 0.95f),
                    shape = RoundedCornerShape(28.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
                    shadowElevation = 10.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Search, contentDescription = null, tint = SoftGold)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Search for safely...", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                    }
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Surface(
                    onClick = { navController.navigate(Screen.Profile.route) },
                    modifier = Modifier.size(56.dp),
                    color = Color(0xFF1A1A1A).copy(alpha = 0.95f),
                    shape = CircleShape,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
                    shadowElevation = 10.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.app_logo),
                            contentDescription = "Profile",
                            modifier = Modifier.size(40.dp).clip(CircleShape)
                        )
                    }
                }
            }

            if (nearbyPlaces.isNotEmpty()) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(nearbyPlaces) { place ->
                        RecommendationPill(place.name ?: "Safe Point") {
                            place.latLng?.let { latLng ->
                                val geoPoint = GeoPoint(latLng.latitude, latLng.longitude)
                                scope.launch {
                                    mapView.controller.animateTo(geoPoint)
                                    mapView.controller.setZoom(18.0)
                                }
                            }
                        }
                    }
                }
            }
        }
        
        Column(
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp).navigationBarsPadding(),
            horizontalAlignment = Alignment.End
        ) {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.Settings.route) },
                containerColor = Color(0xFF1A1A1A),
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.size(54.dp)
            ) {
                Icon(Icons.Default.Settings, contentDescription = null)
            }
            Spacer(modifier = Modifier.height(16.dp))
            FloatingActionButton(
                onClick = { 
                    viewModel.fetchCurrentLocation()
                    currentLocation?.let {
                        val geoPoint = GeoPoint(it.latitude, it.longitude)
                        scope.launch {
                            mapView.controller.animateTo(geoPoint)
                            mapView.controller.setZoom(16.0)
                        }
                    }
                },
                containerColor = Color.White,
                contentColor = Color.Black,
                shape = CircleShape,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(Icons.Default.MyLocation, contentDescription = null)
            }
            Spacer(modifier = Modifier.height(16.dp))
            ExtendedFloatingActionButton(
                onClick = { navController.navigate(Screen.Search.route) },
                containerColor = SoftGold,
                contentColor = Color.Black,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.height(60.dp)
            ) {
                Icon(Icons.Default.Navigation, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text("NAVIGATE SAFELY", fontWeight = FontWeight.Black)
            }
        }
    }
}

@Composable
fun RecommendationPill(name: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        color = Color(0xFF1A1A1A).copy(alpha = 0.9f),
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Shield, contentDescription = null, tint = SoftGold, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(name, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * Creates a Bitmap that includes an icon and a text label for the map.
 */
private fun createLabeledMarkerIcon(context: android.content.Context, place: Place): Drawable {
    val name = place.name ?: "Safe Point"
    val type = place.types?.firstOrNull()
    
    // Choose icon based on type
    val iconRes = when (type) {
        Place.Type.POLICE -> R.drawable.ic_launcher_foreground // Ideally a shield or police icon
        Place.Type.HOSPITAL -> R.drawable.ic_launcher_foreground // Ideally a cross icon
        Place.Type.LIBRARY -> R.drawable.ic_launcher_foreground // Ideally a book icon
        Place.Type.PHARMACY -> R.drawable.ic_launcher_foreground // Ideally a pharmacy icon
        else -> R.drawable.ic_launcher_foreground
    }
    
    val iconColor = when (type) {
        Place.Type.POLICE -> android.graphics.Color.BLUE
        Place.Type.HOSPITAL -> android.graphics.Color.RED
        Place.Type.PHARMACY -> android.graphics.Color.GREEN
        else -> android.graphics.Color.parseColor("#F7C600") // SoftGold
    }

    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 32f
        color = android.graphics.Color.WHITE
        textAlign = Paint.Align.CENTER
        typeface = android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD)
        setShadowLayer(4f, 2f, 2f, android.graphics.Color.BLACK)
    }

    val textBounds = Rect()
    paint.getTextBounds(name, 0, name.length, textBounds)

    val iconSize = 64
    val padding = 16
    val width = Math.max(iconSize, textBounds.width()) + padding * 2
    val height = iconSize + textBounds.height() + padding * 3

    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)

    // Draw Icon (Circle background)
    val circlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = iconColor
        alpha = 200
    }
    canvas.drawCircle(width / 2f, iconSize / 2f + padding, iconSize / 2f, circlePaint)
    
    // Draw icon drawable
    val drawable = ContextCompat.getDrawable(context, iconRes)
    drawable?.let {
        it.setBounds(width / 2 - iconSize / 3, padding + iconSize / 2 - iconSize / 3, width / 2 + iconSize / 3, padding + iconSize / 2 + iconSize / 3)
        it.setTint(android.graphics.Color.WHITE)
        it.draw(canvas)
    }

    // Draw Text
    canvas.drawText(name, width / 2f, (iconSize + padding * 2 + textBounds.height()).toFloat(), paint)

    return BitmapDrawable(context.resources, bitmap)
}
