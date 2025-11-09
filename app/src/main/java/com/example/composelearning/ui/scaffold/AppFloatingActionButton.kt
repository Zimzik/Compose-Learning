package com.example.composelearning.ui.scaffold

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.composelearning.AppRoute
import com.example.composelearning.AppRoute.Tab.Items
import com.example.composelearning.R
import com.example.navigation.NavigationState
import com.example.navigation.Router

@Composable
fun AppFloatingActionButton(
    navigationState: NavigationState,
    router: Router
) {
    FloatingActionButtonContent(navigationState.currentRoute == Items) {
        router.launch(AppRoute.AddItem)
    }
}

@Composable
fun FloatingActionButtonContent(
    shouldShow: Boolean,
    onButtonClickAction: () -> Unit
) {
    if (shouldShow) {
        FloatingActionButton(
            onClick = { onButtonClickAction() }
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = stringResource(R.string.add_action_button_icon)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FloatingActionButtonPreview() {
    FloatingActionButtonContent(true) {}
}