# Specification: Full-screen Screenshot Viewer

## Overview
Implement a full-screen viewer for screenshots within the app details card. When a user clicks on a screenshot, it should expand to fill the screen, allowing for navigation between multiple images.

## Requirements
1. **Full-screen Display:**
    - The viewer must cover the entire screen.
    - The screenshot must maintain its original aspect ratio.
    - The background should be neutral (e.g., black or dark grey).

2. **Navigation:**
    - **Previous/Next Buttons:** Provide buttons to navigate between images.
    - **Boundary Logic:** 
        - The "Previous" button should be disabled or hidden on the first image.
        - The "Next" button should be disabled or hidden on the last image.
    - **Index Indicator:** Display the current image index (e.g., "2 of 4").

3. **Interaction:**
    - **Close Button:** A clear button to exit the viewer and return to the app card.
    - **System Back:** The system back button/gesture must return the user to the app card.
    - **Swipe:** Not required.
    - **Zoom/Pan:** Not required.

4. **Error Handling:**
    - If an image fails to load, display an error message (e.g., "Failed to load image").
    - The error state must also include a "Close" button.

## Verification Criteria
- [ ] Clicking any screenshot opens the full-screen viewer.
- [ ] The image is displayed in the center with its aspect ratio preserved.
- [ ] The "Next" button navigates to the subsequent image and updates the index.
- [ ] The "Previous" button navigates to the previous image and updates the index.
- [ ] The "Previous" button is inactive/hidden on the first image.
- [ ] The "Next" button is inactive/hidden on the last image.
- [ ] Clicking "Close" or the system back button returns the user to the `AppDetailsScreen`.
- [ ] A loading indicator is shown while the image is being fetched.
- [ ] An error message is shown if the image URL is invalid or the network fails.
