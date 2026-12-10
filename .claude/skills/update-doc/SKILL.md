---
name: update-doc
description: Updates the kotlinx-rpc documentation, such as Writerside topics, KDoc and Dokka, README, changelog, migration guides, CLAUDE.md, and skills. Has the checklists for a Kotlin version bump and a library release in the docs.
---

# Update the documentation

| Docs | Location | Notes |
|---|---|---|
| User docs | `docs/pages/kotlinx-rpc/` | Writerside |
| API reference | KDoc in the sources | Dokka writes `docs/pages/api/`. Never edit that directory. |
| `README.md` | Repository root | A PR to `main` can change it only from a `release/*` branch. `.github/workflows/readme.yml` fails other PRs. |
| Agent docs | `CLAUDE.md`, `.claude/skills/` | |
| Docs for people | `docs/environment.md`, `docs/workflow.md`, `docs/troubleshooting.md` | Edit them on request. Don't use them as a source for agent work. |

For a Kotlin version bump or a library release, follow `references/version-bumps.md`.

## Writerside

| File in `docs/pages/kotlinx-rpc/` | Content |
|---|---|
| `topics/` | The topics, in Writerside Markdown. [Markup](#markup) gives the form of each construct. |
| `rpc.tree` | The navigation tree. Add each new topic here. |
| `v.list` | Variables for all topics: `%kotlinx-rpc-version%`, `%kotlin-version%` |
| `writerside.cfg` | The instance version |
| `help-versions.json` | The version switcher of the published website |

- In a code example, use `%kotlinx-rpc-version%` and `%kotlin-version%`, never a literal version.
- `topics/changelog.md` is generated. Change the root `CHANGELOG.md` and run `updateDocsChangelog`.
  `.github/workflows/changelog.yml` checks it.
- `topics/platforms.md` has a generated table. Run `dumpPlatformTable --no-configuration-cache`.
  `.github/workflows/platforms.yml` checks it.
- A migration guide is the topic `topics/0-X-0.md`, with a `<toc-element>` under "Migration guides" in `rpc.tree`.
- `topics/versions.md` lists the supported Kotlin versions.
  `topics/grpc-versions.md` lists the versions of the gRPC, Protobuf, and Buf dependencies.

To build the docs as the CI does, use the `DOCKER_VERSION` from `.github/workflows/docs.yml`:

```bash
docker run --rm --platform linux/amd64 \
  -v "$(pwd)/docs/pages/kotlinx-rpc:/opt/sources/kotlinx-rpc" \
  -v "$(pwd)/artifacts:/opt/artifacts" \
  registry.jetbrains.team/p/writerside/builder/writerside-builder:<DOCKER_VERSION> \
  /bin/bash -c 'export DISPLAY=:99; Xvfb :99 & /opt/builder/bin/idea.sh helpbuilderinspect \
    -source-dir /opt/sources/kotlinx-rpc -product kotlinx-rpc/rpc --runner github \
    -output-dir /opt/artifacts/out'

unzip -q artifacts/out/webHelpRPC2-all.zip -d __docs_preview
open __docs_preview/index.html
```

The builder deletes the output directory before the build, so the output directory can't be a mount point.
The builder writes the result of the link and structure checks to `artifacts/out/report.json`.
The CI runs the same checks with `JetBrains/writerside-checker-action`.

### Markup

Write Markdown where Markdown has the construct. For the other constructs, use the Writerside XML tag in the Markdown file.

| Construct | Form |
|---|---|
| Topic title | `# Title`. The file name without `.md` is the topic ID. |
| Chapter | `## Title {id="chapter-id"}`. Always set the ID: links and published URLs use it. |
| Link to a topic or a chapter | `[text](topic.md#chapter-id)`. With empty text, `[](topic.md)`, the title of the target is the link text. |
| Code block | A fenced block with a lowercase language. |
| Tip | A blockquote. |
| Note, warning | A blockquote, then a `>` line, then `{style="note"}` or `{style="warning"}`. |
| Table | A pipe table. The first row is the header. |
| Table with a list or a line break in a cell | `<table>` in XML, with no blank line inside. |
| Tabs, definition list, procedure, code comparison, TL;DR block | `<tabs>` and `<tab>`, `<deflist>` and `<def>`, `<procedure>` and `<step>`, `<compare>`, `<tldr>`. The content of the inner tag is Markdown, with a blank line after the opening tag and before the closing tag. |
| File path, UI control, bold text | `<path>`, `<control>`, `<b>`. Writerside renders `**text**` as a UI control. |

A chapter ends at the next heading of the same or a higher level.
So put the content of a chapter before its first subchapter.

## KDoc and Dokka

`CLAUDE.md` gives the rule for what gets KDoc. For public API:

- Dokka fails the build on a KDoc warning (`failOnWarning = true`), for public and protected declarations.
- An `@ExperimentalRpcApi` declaration is in the API reference, so it needs KDoc.
  The Dokka plugin in `dokka-plugin/` removes `@InternalRpcApi` declarations.
- `gradle-conventions/src/main/kotlin/conventions-dokka-spec.gradle.kts` has the Dokka configuration.
- To generate the API reference, run `dokkaGenerate`.

## Agent docs

- Update `CLAUDE.md` when modules, build commands, or conventions change. State the current facts only.
- Update a skill when its workflow, a path, or a command changes, or when its instructions gave a wrong result.
  Check that each path and command in the skill exists.
