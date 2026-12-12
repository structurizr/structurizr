# Changelog

## unreleased

## local

- Fixes https://github.com/structurizr/structurizr/issues/137 (Local multi-workspace home page returns HTTP 500 when the data directory contains a directory starting with "-").

## server

 - Fixes https://github.com/structurizr/structurizr/issues/144 (Workspace locked between diagrams edited).

## mcp

- Integrates the previously standalone MCP server via the new [mcp](https://docs.structurizr.com/mcp) command.

## export

- Fixes https://github.com/structurizr/structurizr/issues/142 (Mermaid export: linkStyle default fill:#ffffff paints over subgraph borders).

## 2026.10.26

## local

- Fixes https://github.com/structurizr/structurizr/issues/135 (Decision explorer graph overflows its modal on wide screens).

## server

- Fixes https://github.com/structurizr/structurizr/issues/135 (Decision explorer graph overflows its modal on wide screens).

## inspect

- Fixes https://github.com/structurizr/structurizr/issues/131 (inspect exits successfully when 256 violations are shown).

## 2026.09.19

### local

- Enhances quick navigation feature to include all workspaces on home page, irrespective of pagination (https://github.com/structurizr/structurizr/discussions/128).
- Fixes https://github.com/structurizr/structurizr/issues/130 (Implied/linked relationships not highlighted according to selected perspective). 

### server

- Enhances quick navigation feature to include all workspaces on home page, irrespective of pagination (https://github.com/structurizr/structurizr/discussions/128).
- Fixes https://github.com/structurizr/structurizr/issues/130 (Implied/linked relationships not highlighted according to selected perspective).

### playground

- Fixes https://github.com/structurizr/structurizr/issues/130 (Implied/linked relationships not highlighted according to selected perspective).

## 2026.06.28

### server

- Fixes https://github.com/structurizr/structurizr/issues/110 ("Link to diagram" in embed diagram lead to different URL between Structurizr SaaS and Structurizr self-hosted instance).

### export

- Fixes https://github.com/structurizr/structurizr/issues/109 (Exporting static site with embedded themes fails when using workspace in JSON format).

### generate

- Fixes https://github.com/structurizr/structurizr/issues/106 ("generate system-landscape" is repeating tags).
- Fixes https://github.com/structurizr/structurizr/issues/107 ("generate system-landscape" dropping aggregated tags).

## 2026.05.22

- Security updates and minor bug fixes.

## 2026.05.16

- Updates Structurizr for Java library to [v6.2.1](https://github.com/structurizr/structurizr/releases/tag/v6.2.1).

### server

- Adds an endpoint to regenerate the workspace API key (`POST /api/workspace/{workspaceId}/apikey/regenerate`).
- Adds a [diagram level indicator](https://docs.structurizr.com/server/diagrams/viewer#diagram-level-indicator) and [diagram navigator](https://docs.structurizr.com/server/diagrams/viewer#diagram-navigator) to the diagram viewer.
- Adds highlight.js support for code blocks in Markdown/AsciiDoc documentation and decisions.

### local

- Adds a [diagram level indicator](https://docs.structurizr.com/server/diagrams/viewer#diagram-level-indicator) and [diagram navigator](https://docs.structurizr.com/server/diagrams/viewer#diagram-navigator) to the diagram viewer.
- Adds highlight.js support for code blocks in Markdown/AsciiDoc documentation and decisions.

### regenerate-apikey

- Adds a `regenerate-apikey` command to regenerate the API key for a server workspace.

## 2026.04.19

- Updates Structurizr for Java library to [v6.2.0](https://github.com/structurizr/structurizr/releases/tag/v6.2.0).
- There are now two versions of the prebuilt binaries - see [Prebuilt binaries](https://docs.structurizr.com/binaries) for details. 

### local

- Fixes https://github.com/structurizr/structurizr/issues/51 (window.location.hash not scrolled to on refresh).
- Adds support for Markdown footnotes (https://github.com/structurizr/structurizr/issues/38).

### server

- Fixes https://github.com/structurizr/structurizr/issues/51 (window.location.hash not scrolled to on refresh).
- Adds support for Markdown footnotes (https://github.com/structurizr/structurizr/issues/38).
- Replaces `-` with `.` in configuration property names.

### pull

- Don't create archive versions of workspace.

### export

- Adds support for `export -format png|svg -url <url>` - see https://docs.structurizr.com/export
- Adds support for `export -format png|svg -workspace <file>` - see https://docs.structurizr.com/export

### generate

- Adds a `generate system-landscape` command - see https://docs.structurizr.com/generate.

## 2026.03.06

- Adds [perspective specific styles](https://docs.structurizr.com/dsl/cookbook/perspectives-static/) for elements and relationships.
- Adds support for [dynamic perspectives](https://docs.structurizr.com/dsl/cookbook/perspectives-dynamic/).
- Adds a way to install themes when using `push`, `validate`, etc commands - see [Installing themes](https://docs.structurizr.com/server/diagrams/themes#installing-themes).
- Removes `-themes` parameter from the `export` command in favour of the above.

### server

- Changes the output from the `GET /api/workspace/<id>/branches` endpoint.
- Fixes https://github.com/structurizr/structurizr/issues/34 (JSON endpoint produces text/plain instead of application/json).
- Adds a workspace size limit of 1MB (configurable via `structurizr.workspace.maxsize`).
- Renames configuration property `structurizr.maxworkspaceversions` to `structurizr.workspace.maxversions`.
- Documentation search results now link to subsections (https://github.com/structurizr/structurizr/issues/2).
- Adds API endpoints to upload images to a workspace - `/api/workspace/{workspaceId}/images/{filename}` and `/api/workspace/{workspaceId}/branch/{branch}/images/{filename}`.
- Fixes https://github.com/structurizr/structurizr/issues/40 (Diagram thumbnails rendered very small when using structurizr local with Firefox).

### local

- Adds a workspace size limit of 1MB (configurable via `structurizr.workspace.maxsize`).
- Documentation search results now link to subsections (https://github.com/structurizr/structurizr/issues/2).
- Fixes https://github.com/structurizr/structurizr/issues/40 (Diagram thumbnails rendered very small when using structurizr local with Firefox). 

### playground

- Adds a workspace size limit of 1MB (configurable via `structurizr.workspace.maxsize`).

### export

- Diagrams can be bookmarked in static site exports by copying the URL (including the hash).

### branches

- Adds a `-json` flag to enable JSON output.

### create

- Adds a `create` command to create a workspace on a Structurizr server.

### delete

- Adds the ability to delete a workspace (admin API key is required).
- Confirmation prompt added.
- Adds a `-force` flag to force deletion (non-interactive/quiet mode).

### pull

- Removes support for `-id *` in favour of making `-id` optional.
- Adds a `-json` flag to enable JSON output (works only when pulling a single workspace).

### push

- Adds a `-trim <true|false>` parameter to run `Workspace.trim()` before pushing the workspace.
- Adds a `-image <file>` parameter to upload an image to a workspace.

### inspect

- Uses stdout rather than `log.info()`.

### list

- Uses stdout rather than `log.info()`.

## 2026.02.01

- Adds `com.structurizr.dsl.plugin.documentation.PlantUML` plugin.
- Adds `com.structurizr.dsl.plugin.documentation.Mermaid` plugin.

### local

- Removes Graphviz integration from the diagram viewer/editor; uses browser-based Dagre instead.
- Removes font and icon configuration via "branding".
- A workspace icon can now be sourced from an element style named `Workspace:Icon`.
- Diagrams are now editable after clicking the "edit" button on the diagram viewer.
- Removes support for Lite's `STRUCTURIZR_WORKSPACE_PATH` and `STRUCTURIZR_WORKSPACE_FILENAME` (use multi-workspace mode instead).
- Removes support for Lite's auto-sync.
- Diagram editor UI/UX improvements and bug fixes.
- Adds a theme browser to display installed themes (/themes).
- Configuration items can be specified as `structurizr.xxx` properties in `structurizr.properties` file, or via `STRUCTURIZR_XXX` environment variables.
- Adds a way to install themes via a property named `structurizr.themes`.

### server

- Open core
  - Removes Graphviz integration from the diagram viewer/editor; uses browser-based Dagre instead.
  - Removes font and icon configuration via "branding".
  - A workspace icon can now be sourced from an element style named `Workspace:Icon`.
  - Authentication is disabled by default.
  - No API key required for API calls when authentication is disabled.
  - Adds API endpoint to get branches.
  - Adds API endpoint to delete a branch.
  - Simplifies the iframe embed code.
  - Added ability to publish SVG exports for image embeds.
  - Diagram editor UI/UX improvements and bug fixes.
  - Adds a theme browser to display installed themes (/themes).
  - Branch can be specified with iframe embed.
  - Tags can be specified with iframe embed.
  - Removes the `/theme` endpoints for workspaces.
  - Adds a way to install themes via a property named `structurizr.themes`.
- Closed extensions
  - Adds a `fixed` authentication variant (username/password specified via config).
  - Simplifies role-based access.
  - Simplifies workspace visibility (public and sharing links).
  - Simplifies API authorisation (HMAC scheme replaced with API key).
  - Adds a way to regenerate workspace API keys from the UI (workspace settings page).

### playground

- Adds a new [playground](https://playground.structurizr.com).

### pull

- Workspace ID of `*` can be used to pull all workspaces (requires the admin API key).

### branches

- Adds a `branches` command to list workspace branches.

### delete

- Adds a `delete` command to delete a workspace branch.

### export

- Adds a way to suppress the introduction modal on the static site export.
- `Workspace:Icon` element style icon used on static site introduction modal.