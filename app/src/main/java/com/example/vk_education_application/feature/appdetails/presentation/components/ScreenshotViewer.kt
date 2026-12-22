package com.example.vk_education_application.feature.appdetails.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

/**
 * Full-screen viewer for app screenshots.
 *
 * @param urls List of URLs for the screenshots.
 * @param onDismiss Callback to close the viewer.
 */
@Composable
fun ScreenshotViewer(
    urls: List<String>,
    onDismiss: () -> Unit,
) {
    if (urls.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
            Text("No screenshots available", color = Color.White, modifier = Modifier.align(Alignment.Center))
            Button(onClick = onDismiss, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)) {
                Text("Close")
            }
        }
        return
    }

    val pagerState = rememberPagerState(pageCount = { urls.size })

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 32.dp),
            pageSpacing = 16.dp,
            modifier = Modifier.fillMaxSize(),
        ) { page ->
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                AsyncImage(
                    model = urls[page],
                    contentDescription = "Screenshot ${page + 1}",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit,
                )
            }
        }

        // Top Navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onDismiss) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }

            Text(
                text = "${pagerState.currentPage + 1} of ${urls.size}",
                color = Color.White
            )
        }

        // Bottom Navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Button(
                enabled = pagerState.currentPage > 0,
                onClick = { pagerState.scrollTo(pagerState.currentPage - 1) },
            ) {
                Icon(Icons.Filled.KeyboardArrowLeft, contentDescription = "Previous")
            }
            Button(
                enabled = pagerState.currentPage < urls.size - 1,
                onClick = { pagerState.scrollTo(pagerState.currentPage + 1) },
            ) {
                Icon(Icons.Filled.KeyboardArrowRight, contentDescription = "Next")
            }
        }
    }
}
