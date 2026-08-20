package com.example.demo_nightsafe.domain.use_case

import com.example.demo_nightsafe.domain.model.LocationPoint
import javax.inject.Inject

class CalculateSafetyScoreUseCase @Inject constructor() {
    operator fun invoke(points: List<LocationPoint>): Int {
        // Logic to calculate safety based on lighting, crowd, etc.
        // For now, return a mock score
        return (60..98).random()
    }
}
