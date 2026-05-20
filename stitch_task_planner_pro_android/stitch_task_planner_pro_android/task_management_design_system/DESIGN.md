---
name: Task Management Design System
colors:
  surface: '#f7f9fc'
  surface-dim: '#d8dadd'
  surface-bright: '#f7f9fc'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f2f4f7'
  surface-container: '#eceef1'
  surface-container-high: '#e6e8eb'
  surface-container-highest: '#e0e3e6'
  on-surface: '#191c1e'
  on-surface-variant: '#494456'
  inverse-surface: '#2d3133'
  inverse-on-surface: '#eff1f4'
  outline: '#7a7488'
  outline-variant: '#cbc3d9'
  surface-tint: '#6d23f9'
  primary: '#4800b2'
  on-primary: '#ffffff'
  primary-container: '#6200ee'
  on-primary-container: '#d0beff'
  inverse-primary: '#cfbdff'
  secondary: '#006a60'
  on-secondary: '#ffffff'
  secondary-container: '#4af8e3'
  on-secondary-container: '#006f64'
  tertiary: '#3b0db6'
  on-tertiary: '#ffffff'
  tertiary-container: '#5335cd'
  on-tertiary-container: '#cbc1ff'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#e8ddff'
  primary-fixed-dim: '#cfbdff'
  on-primary-fixed: '#22005d'
  on-primary-fixed-variant: '#5300cd'
  secondary-fixed: '#4ffbe6'
  secondary-fixed-dim: '#17deca'
  on-secondary-fixed: '#00201c'
  on-secondary-fixed-variant: '#005048'
  tertiary-fixed: '#e5deff'
  tertiary-fixed-dim: '#c9bfff'
  on-tertiary-fixed: '#1a0063'
  on-tertiary-fixed-variant: '#4622c0'
  background: '#f7f9fc'
  on-background: '#191c1e'
  surface-variant: '#e0e3e6'
typography:
  display-lg:
    fontFamily: Inter
    fontSize: 57px
    fontWeight: '400'
    lineHeight: 64px
    letterSpacing: -0.25px
  headline-lg:
    fontFamily: Inter
    fontSize: 32px
    fontWeight: '600'
    lineHeight: 40px
  headline-lg-mobile:
    fontFamily: Inter
    fontSize: 28px
    fontWeight: '600'
    lineHeight: 36px
  title-lg:
    fontFamily: Inter
    fontSize: 22px
    fontWeight: '500'
    lineHeight: 28px
  title-md:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: '500'
    lineHeight: 24px
    letterSpacing: 0.15px
  body-lg:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
    letterSpacing: 0.5px
  body-md:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '400'
    lineHeight: 20px
    letterSpacing: 0.25px
  label-lg:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.1px
  label-md:
    fontFamily: Inter
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.5px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  baseline: 8px
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
  margin-mobile: 16px
  margin-tablet: 24px
  gutter: 16px
---

## Brand & Style

The design system is engineered for high-performance productivity and cognitive clarity. It targets professionals and teams who require a reliable, distraction-free environment to manage complex workflows. The aesthetic follows a **Corporate / Modern** approach, heavily influenced by Material Design 3 (M3) principles, prioritizing functionalism and ease of implementation in native Android environments.

The UI should evoke a sense of organized calm. By utilizing expansive whitespace, a disciplined color palette, and clear typographic hierarchies, the design system ensures that the user's focus remains entirely on their tasks. It strikes a balance between the authority of enterprise software and the approachability of modern consumer apps.

## Colors

The palette is anchored by a vibrant, modern purple primary color, providing strong brand recognition and clear interactive cues. The background uses a very light cool-grey (#F5F7FA) to reduce eye strain and differentiate the canvas from white interactive surfaces.

- **Primary:** Used for key action drivers, active states, and the Floating Action Button (FAB).
- **Secondary:** A bright teal used sparingly for accents, success states, or secondary categories.
- **Surface:** Pure white (#FFFFFF) is reserved for cards and sheets to create a clear "layer" above the background.
- **Neutral:** Utilized for structural elements, borders, and disabled states.

## Typography

The typography system utilizes **Inter** for its exceptional legibility and systematic weight distribution. The hierarchy is strictly enforced to guide the user through task lists and complex data views.

- **Headlines:** Reserved for page titles and high-level section headers.
- **Titles:** Used for card headings and modal titles.
- **Body:** The workhorse for task descriptions and general content.
- **Labels:** Applied to buttons, chips, and metadata (dates, tags).

For mobile devices, larger display styles scale down slightly to ensure they fit within narrower viewports without excessive line-wrapping.

## Layout & Spacing

This design system adheres to a strict **8dp grid system**, consistent with standard Android development practices. All components, icons, and layout structures must align to 8px increments (or 4px for fine-tuning).

- **Mobile (0-599dp):** 4-column fluid grid, 16dp margins, 16dp gutters.
- **Tablet (600-839dp):** 8-column fluid grid, 24dp margins, 16dp gutters.
- **Desktop (840dp+):** 12-column fixed-width grid (max-width 1200dp), centered with 24dp gutters.

Spacing between elements should follow the hierarchy of information; for example, use `md` (16px) for spacing between cards and `sm` (8px) for spacing within a card's internal content.

## Elevation & Depth

Visual hierarchy is established using **Tonal Layers** and **Ambient Shadows**. This design system avoids harsh, high-contrast shadows in favor of soft, diffused depth.

- **Level 0 (Background):** #F5F7FA, no shadow.
- **Level 1 (Cards/Lists):** White surface with a 2dp-equivalent soft shadow (Blur: 4px, Y: 2px, Opacity: 8% Black).
- **Level 2 (App Bar/Bottom Sheets):** White surface with a 4dp-equivalent shadow.
- **Level 3 (FAB/Dialogs):** White or Primary surface with an 8dp-equivalent shadow (Blur: 12px, Y: 6px, Opacity: 12% Primary Color).

Depth is also reinforced through tonal overlays; as a surface rises in elevation, it receives a subtle semi-transparent overlay of the primary color to indicate its proximity to the light source.

## Shapes

The shape language is defined by **Rounded** geometry to promote an approachable and modern feel.

- **Components (Buttons, Inputs):** 8px corner radius (Medium).
- **Cards & Sheets:** 16px corner radius (Large) to create a distinct, soft container.
- **Chips & FABs:** Fully rounded (Pill-shaped) to distinguish them as high-interaction touch targets.

The consistency of these radii ensures that the UI feels cohesive and tailored for modern Android hardware with rounded screen corners.

## Components

### Buttons & FAB
- **Primary Button:** Filled with primary color, 8px radius, Label-LG typography.
- **FAB:** 56x56dp (regular) or 40x40dp (small), pill-shaped, primary color with Level 3 elevation. Always positioned in the bottom-right corner.

### Cards
- **Task Cards:** White surface, 16px radius, Level 1 shadow. Internal padding of 16px. Use a subtle 1px border (#E0E0E0) only if shadows are disabled for performance.

### Chips
- **Status/Tag Chips:** Height 32dp, 16px radius (pill), Body-MD typography. Use primary-light container (low opacity primary color) for active states and neutral-light for inactive.

### Input Fields
- **Text Fields:** Outlined style with 8px radius. Active state uses 2dp primary border. Placeholder text in neutral-grey.

### Navigation
- **App Bar:** Top-aligned, 56dp height, Title-LG typography. No shadow on scroll-up; subtle shadow or tonal tint on scroll-down.
- **Navigation Rail/Bar:** Use for primary destination switching, following M3 iconography standards.

### Selection Controls
- **Checkboxes:** 8px radius on the box itself. Primary color when checked.
- **Radio Buttons:** Standard circular format with primary color selection.