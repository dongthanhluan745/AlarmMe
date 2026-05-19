package com.kiddev.alarmme.ui.home

sealed interface HomeDialog {
    data object None : HomeDialog
    data object PermissionRequired
    data object ActivateProtection
    data object DeactivateProtection
}


data class HomeUiState(
    val permissionsGranted: Boolean = false,      // Phase 1: false cứng để test permission dialog
    val isProtectionActive: Boolean = false,
    val dialog: HomeDialog = HomeDialog.None,
)