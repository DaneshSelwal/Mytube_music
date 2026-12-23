# Review of 95 automated pull requests

Reviewed against main at `66b0f75`. Each decision concerns the idea in the diff. No bot branch was merged directly. **Adopt** takes the change, **Adapt** keeps the useful part with revisions, and **Duplicate** points to coverage elsewhere. Generated caches, bot journals, unrelated workflow edits and timing loops were excluded. The debug workflow requests SDK 34 packages explicitly because the default SDK setup failed on the obsolete `tools` package.

## Review criteria

- The LRC reader must find the first valid tag anywhere on a line, accept two or three fractional digits, preserve remaining text and sort equal times stably.
- Library grouping must preserve track order and keep artist counts consistent with the displayed songs. Search must preserve case-insensitive matching.
- An optimization must eliminate identifiable work without changing results. No device speed measurements are claimed.

| PR | Topic | Decision | Reason |
| ---: | --- | --- | --- |
| [#22](https://github.com/DaneshSelwal/Mytube_music/pull/22) | Cleartext traffic | Adopt | Explicitly disable cleartext for the whole app. |
| [#68](https://github.com/DaneshSelwal/Mytube_music/pull/68) | Android backup | Adopt | Exclude the local library from Android backup. |
| [#82](https://github.com/DaneshSelwal/Mytube_music/pull/82) | Android backup | Duplicate | Same manifest flag as #68. |
| [#70](https://github.com/DaneshSelwal/Mytube_music/pull/70) | Artwork URL rewrite | Reject | Replacing a substring can corrupt a secure URL containing an HTTP parameter. |
| [#80](https://github.com/DaneshSelwal/Mytube_music/pull/80) | Artwork URL rewrite | Reject | Changing the scheme assumes the server supports HTTPS and skips later valid candidates. |
| [#83](https://github.com/DaneshSelwal/Mytube_music/pull/83) | Artwork URL selection | Adapt | Parse HTTPS URLs and block protocol downgrades instead of trusting a prefix. |
| [#24](https://github.com/DaneshSelwal/Mytube_music/pull/24) | Artwork requests | Reject | The callback can lose an open response on cancellation and leaves HTML fetching blocking. |
| [#95](https://github.com/DaneshSelwal/Mytube_music/pull/95) | Artwork requests | Reject | Resuming a cancelled continuation can leak the response. Keep scoped IO and close responses. |
| [#74](https://github.com/DaneshSelwal/Mytube_music/pull/74) | Retriever pool | Reject | Idle native retrievers can retain file handles and state across tracks. |
| [#78](https://github.com/DaneshSelwal/Mytube_music/pull/78) | Retriever pool | Reject | Idle native retrievers can retain file handles and state across tracks. |
| [#108](https://github.com/DaneshSelwal/Mytube_music/pull/108) | Retriever pool | Reject | Idle native retrievers can retain file handles and state across tracks. |
| [#27](https://github.com/DaneshSelwal/Mytube_music/pull/27) | Artist album counts | Adapt | Compute distinct counts off the UI thread and publish them together with tracks. |
| [#36](https://github.com/DaneshSelwal/Mytube_music/pull/36) | Artist album counts | Duplicate | A separate count flow can briefly display zero for a populated artist. |
| [#57](https://github.com/DaneshSelwal/Mytube_music/pull/57) | Artist album counts | Duplicate | A separate count flow can briefly display zero for a populated artist. |
| [#66](https://github.com/DaneshSelwal/Mytube_music/pull/66) | Artist album counts | Duplicate | A separate count flow can briefly display zero for a populated artist. |
| [#85](https://github.com/DaneshSelwal/Mytube_music/pull/85) | Artist album counts | Duplicate | A separate count flow can briefly display zero for a populated artist. |
| [#52](https://github.com/DaneshSelwal/Mytube_music/pull/52) | Artist album counts | Duplicate | A fallback count of one can be stale. Use the grouped result from #27. |
| [#87](https://github.com/DaneshSelwal/Mytube_music/pull/87) | Artist album counts | Duplicate | A fallback count of one can be stale. Use the grouped result from #27. |
| [#89](https://github.com/DaneshSelwal/Mytube_music/pull/89) | Artist album counts | Duplicate | A fallback count of one can be stale. Use the grouped result from #27. |
| [#38](https://github.com/DaneshSelwal/Mytube_music/pull/38) | Artist album counts | Reject | Only changes the bot journal. No grid implementation. |
| [#111](https://github.com/DaneshSelwal/Mytube_music/pull/111) | Grid lists | Adapt | Build ordered album and artist lists on library changes instead of during composition. |
| [#31](https://github.com/DaneshSelwal/Mytube_music/pull/31) | Search debounce | Already present | Main already debounces nonblank queries and filters on Dispatchers.Default. |
| [#33](https://github.com/DaneshSelwal/Mytube_music/pull/33) | Lowercase search keys | Reject | Cached lowercase strings retain more memory and change Unicode case matching. |
| [#40](https://github.com/DaneshSelwal/Mytube_music/pull/40) | Lowercase search keys | Reject | Cached lowercase strings retain more memory and change Unicode case matching. |
| [#49](https://github.com/DaneshSelwal/Mytube_music/pull/49) | Lowercase search keys | Reject | Cached lowercase strings retain more memory and change Unicode case matching. |
| [#91](https://github.com/DaneshSelwal/Mytube_music/pull/91) | Filename splitting | Reject | Only removes SDK setup from workflows. No filename code. |
| [#99](https://github.com/DaneshSelwal/Mytube_music/pull/99) | Filename splitting | Adapt | Avoid split and join while retaining left-to-right handling of overlapping delimiters. |
| [#72](https://github.com/DaneshSelwal/Mytube_music/pull/72) | Concurrent deletes | Reject | Launching more coroutines does not remove the SQLite single-writer limit. |
| [#81](https://github.com/DaneshSelwal/Mytube_music/pull/81) | Concurrent deletes | Reject | Launching more coroutines does not remove the SQLite single-writer limit. |
| [#93](https://github.com/DaneshSelwal/Mytube_music/pull/93) | Batched deletes | Adapt | Use one Room transaction for nonempty deletes and retain 900-URI chunks. |
| [#105](https://github.com/DaneshSelwal/Mytube_music/pull/105) | LRC timestamp scan | Adapt | Scan successive brackets with bounded digit checks and sort in place. |
| [#35](https://github.com/DaneshSelwal/Mytube_music/pull/35) | LRC bracket search | Duplicate | Same useful prefix search as #105. Fixed offsets avoid repeated closing-bracket searches. |
| [#45](https://github.com/DaneshSelwal/Mytube_music/pull/45) | LRC bracket search | Duplicate | Same useful prefix search as #105. Fixed offsets avoid repeated closing-bracket searches. |
| [#41](https://github.com/DaneshSelwal/Mytube_music/pull/41) | LRC bracket search | Duplicate | Covered by the first-valid-tag scan in #105. |
| [#50](https://github.com/DaneshSelwal/Mytube_music/pull/50) | LRC bracket search | Duplicate | Covered by the first-valid-tag scan in #105. |
| [#48](https://github.com/DaneshSelwal/Mytube_music/pull/48) | LRC prefix tests | Adapt | Keep the text-before-timestamp regression case with the shared scanner. |
| [#28](https://github.com/DaneshSelwal/Mytube_music/pull/28) | LRC regex fallback | Reject | Two parsing paths duplicate validation. One scanner handles prefixes and ordinary lines. |
| [#32](https://github.com/DaneshSelwal/Mytube_music/pull/32) | LRC regex fallback | Reject | Two parsing paths duplicate validation. One scanner handles prefixes and ordinary lines. |
| [#54](https://github.com/DaneshSelwal/Mytube_music/pull/54) | LRC regex fallback | Reject | Two parsing paths duplicate validation. One scanner handles prefixes and ordinary lines. |
| [#34](https://github.com/DaneshSelwal/Mytube_music/pull/34) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#37](https://github.com/DaneshSelwal/Mytube_music/pull/37) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#39](https://github.com/DaneshSelwal/Mytube_music/pull/39) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#42](https://github.com/DaneshSelwal/Mytube_music/pull/42) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#43](https://github.com/DaneshSelwal/Mytube_music/pull/43) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#44](https://github.com/DaneshSelwal/Mytube_music/pull/44) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#47](https://github.com/DaneshSelwal/Mytube_music/pull/47) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#51](https://github.com/DaneshSelwal/Mytube_music/pull/51) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#53](https://github.com/DaneshSelwal/Mytube_music/pull/53) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#101](https://github.com/DaneshSelwal/Mytube_music/pull/101) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#103](https://github.com/DaneshSelwal/Mytube_music/pull/103) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#107](https://github.com/DaneshSelwal/Mytube_music/pull/107) | LRC leading tag | Reject | Requiring a timestamp at the start drops valid lines with a text prefix. |
| [#55](https://github.com/DaneshSelwal/Mytube_music/pull/55) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#62](https://github.com/DaneshSelwal/Mytube_music/pull/62) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#63](https://github.com/DaneshSelwal/Mytube_music/pull/63) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#64](https://github.com/DaneshSelwal/Mytube_music/pull/64) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#65](https://github.com/DaneshSelwal/Mytube_music/pull/65) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#84](https://github.com/DaneshSelwal/Mytube_music/pull/84) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#88](https://github.com/DaneshSelwal/Mytube_music/pull/88) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#96](https://github.com/DaneshSelwal/Mytube_music/pull/96) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#98](https://github.com/DaneshSelwal/Mytube_music/pull/98) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#102](https://github.com/DaneshSelwal/Mytube_music/pull/102) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#104](https://github.com/DaneshSelwal/Mytube_music/pull/104) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#106](https://github.com/DaneshSelwal/Mytube_music/pull/106) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#109](https://github.com/DaneshSelwal/Mytube_music/pull/109) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#110](https://github.com/DaneshSelwal/Mytube_music/pull/110) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#112](https://github.com/DaneshSelwal/Mytube_music/pull/112) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#113](https://github.com/DaneshSelwal/Mytube_music/pull/113) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#114](https://github.com/DaneshSelwal/Mytube_music/pull/114) | LRC first bracket | Reject | A malformed or metadata tag before a valid timestamp hides the lyric. |
| [#46](https://github.com/DaneshSelwal/Mytube_music/pull/46) | LRC line traversal | Adapt | Use lineSequence to avoid a full line list while preserving CR, LF and CRLF. |
| [#97](https://github.com/DaneshSelwal/Mytube_music/pull/97) | LRC line traversal | Reject | Splitting only on LF loses standalone CR boundaries. |
| [#56](https://github.com/DaneshSelwal/Mytube_music/pull/56) | LRC whitespace | Reject | The parser diff only strips spaces from a blank line. |
| [#86](https://github.com/DaneshSelwal/Mytube_music/pull/86) | LRC whitespace | Reject | The parser diff only strips spaces from a blank line. |
| [#61](https://github.com/DaneshSelwal/Mytube_music/pull/61) | LRC workflow edits | Reject | Removes SDK setup without changing the parser. |
| [#100](https://github.com/DaneshSelwal/Mytube_music/pull/100) | LRC workflow edits | Reject | Removes SDK setup without changing the parser. |
| [#23](https://github.com/DaneshSelwal/Mytube_music/pull/23) | LRC parsing tests | Adapt | Cover precision, sorting and empty text without patch backups or generated files. |
| [#30](https://github.com/DaneshSelwal/Mytube_music/pull/30) | LRC file tests | Adapt | Use an isolated temporary directory for missing and readable sidecars. |
| [#90](https://github.com/DaneshSelwal/Mytube_music/pull/90) | LRC file tests | Duplicate | Missing-file behavior is included with #30. |
| [#60](https://github.com/DaneshSelwal/Mytube_music/pull/60) | LRC parsing tests | Duplicate | Valid timestamps and ordering share the regression suite from #23. |
| [#73](https://github.com/DaneshSelwal/Mytube_music/pull/73) | LRC parsing tests | Duplicate | Valid timestamps and ordering share the regression suite from #23. |
| [#77](https://github.com/DaneshSelwal/Mytube_music/pull/77) | LRC parsing tests | Duplicate | Valid timestamps and ordering share the regression suite from #23. |
| [#94](https://github.com/DaneshSelwal/Mytube_music/pull/94) | LRC parsing tests | Duplicate | Valid timestamps and ordering share the regression suite from #23. |
| [#67](https://github.com/DaneshSelwal/Mytube_music/pull/67) | LRC benchmark | Reject | Timing copied parsers does not verify the production implementation. |
| [#29](https://github.com/DaneshSelwal/Mytube_music/pull/29) | Duration tests | Adapt | Cover zero, truncation and total minutes with a controlled formatting locale. |
| [#58](https://github.com/DaneshSelwal/Mytube_music/pull/58) | Duration tests | Duplicate | The over-an-hour case is included in the duration suite. |
| [#92](https://github.com/DaneshSelwal/Mytube_music/pull/92) | Duration tests | Duplicate | The over-an-hour case is included in the duration suite. |
| [#20](https://github.com/DaneshSelwal/Mytube_music/pull/20) | Artwork imports | Adopt | Remove the unused OkHttp object while keeping OkHttpClient. |
| [#79](https://github.com/DaneshSelwal/Mytube_music/pull/79) | Artwork imports | Duplicate | Same unused import as #20. |
| [#21](https://github.com/DaneshSelwal/Mytube_music/pull/21) | Library imports | Adopt | Scanning uses MediaStore and needs no retriever. |
| [#25](https://github.com/DaneshSelwal/Mytube_music/pull/25) | Home icons | Adopt | The four playback icons are unused by HomeScreen. |
| [#26](https://github.com/DaneshSelwal/Mytube_music/pull/26) | Mini player color | Adopt | Theme tokens supply the colors without a Color reference. |
| [#59](https://github.com/DaneshSelwal/Mytube_music/pull/59) | Mini player icon | Adopt | The component does not use MusicNote. |
| [#69](https://github.com/DaneshSelwal/Mytube_music/pull/69) | Shake detection | Adopt | The detector does not call sqrt. |
| [#71](https://github.com/DaneshSelwal/Mytube_music/pull/71) | Navigation imports | Duplicate | The single removal is included in #75. |
| [#75](https://github.com/DaneshSelwal/Mytube_music/pull/75) | Navigation imports | Adopt | Transitions use horizontal slides and fades only. |
| [#76](https://github.com/DaneshSelwal/Mytube_music/pull/76) | Navigation imports | Duplicate | Same two vertical animation imports as #75. |
