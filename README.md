# Лаборатори 15 — Git workflow, PR review ба CI

Ч. Мөнхбаяр — B242270045

F.CSA313, 2026-12-18. Ганцаарчилсан хувилбар; хамтрагчгүй, required approvals = 0.

## Ажлын орчин

Локал ажиллуулалт Windows, JDK 17, Maven ашигласан. [Бүтэн хувилбарын гаралт](results/versions.txt):

```text
java version "17.0.12" 2024-07-16 LTS
Java(TM) SE Runtime Environment (build 17.0.12+8-LTS-286)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.12+8-LTS-286, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: C:\Users\Dell G15\Desktop\Shutis\juniorYear\ProgrammingQuality\Lab001\.tools\apache-maven-3.10.0
Java version: 17.0.12, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-17
Default locale: en_US, platform encoding: Cp1252, time zone: Asia/Ulaanbaatar
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

GitHub Actions нь `ubuntu-latest`, Temurin 17, Starter-ийн `mvn -B verify` командыг ашигласан. Codex код, тест, тайланг бэлтгэх болон команд ажиллуулахад оролцсон. AI-assisted self-review-ийн сэтгэгдэл, шийдвэрийг ил тод тэмдэглэсэн.

## Main-ийн хамгаалалт

[Ruleset](results/branch-protection.json): Active, main дээр PR шаардлагатай, required approvals 0, `build` status check, up-to-date branch, force push хориотой, bypass жагсаалт хоосон. [Бодит шууд push-ийн татгалзалт](results/direct-push-rejected.txt):

```text
GH013: Repository rule violations found for refs/heads/main.
Changes must be made through a pull request.
Required status check "build" is expected.
```

Түр локал README commit-ийг сервер хүлээж аваагүй. Локал main-ийг origin/main руу буцааж, дараагийн өөрчлөлтүүдийг PR-аар оруулсан.

## PR #1 — multiply, divide

[https://github.com/mubabne/lab15-sqat/pull/1](https://github.com/mubabne/lab15-sqat/pull/1)

Starter-ийн 4 тестийг хадгалж, үржвэрийн 6, хуваалтын 7, тэг хуваарийн 3 кейс нэмсэн. `divide(-7, 2) = -3` нь Java-гийн тэг рүү таслах хуваалтыг шалгана. Хуваарь 0 үед IllegalArgumentException ба Starter TODO-д заасан мессежийг шалгасан. Review-ийн дараах [локал build](results/mvn-verify-pr1-reviewed.txt) 20 тест, 0 failure, Checkstyle 0, 100% line coverage; [CI](https://github.com/mubabne/lab15-sqat/actions/runs/50220645182) ногоон.

PR 2026-12-18T10:52:14+08:00 цагт нээгдэж, solo review 2026-12-18T11:52:57+08:00 цагт хийгдсэн тул нэг цагийн завсар хангагдсан. [Claude-ийн бүтэн AI review](review-ai.md)-г тусад нь хадгалсан. Доорх нь Codex-ийн тусламжтай self-review ба AI саналуудын шийдвэр; хамтрагчийн review гэж үзүүлээгүй.

| Олдвор / асуулт | Checklist | Шийдвэр |
|---|---|---|
| Тэг хуваарийн exception мессежийг шалгаагүй | Тест | Хүлээн авч, -1/0/1 numerator дээр getMessage() assertion нэмсэн; 20 тест ногоон. |
| Хуваалтын Javadoc таслах дүрэм болон 0 хуваарийн гэрээг тодруулаагүй | Уншигдах байдал / зөв байдал | Хүлээн авч, тэг рүү таслах тайлбар болон @throws IllegalArgumentException нэмсэн; тооцооны код хэвээр. |

AI-ийн overflow хоёр асуултыг кодын алдаа гэж тооцоогүй: даалгавар шинэ overflow exception шаардаагүй тул Java int үйлдлийг хадгалсан. Diff-д PR-ын тайлбар харагдахгүй гэсэн асуултад юу/яагаад/хэрхэн гэсэн 6 өгүүлбэртэй PR болон Checks-ийг заасан. DisplayName import нь Starter-ийн тестүүдэд ашиглагдсан, шинэ parameter display name нь сонголтот сайжруулалт тул шаардлагатай засвар гэж тооцоогүй. Эдгээр шийдвэрийн тайлбар PR-ын review сэтгэгдэлд бий.

## PR #2 — гурван хаалганы түүх

[https://github.com/mubabne/lab15-sqat/pull/2](https://github.com/mubabne/lab15-sqat/pull/2)

| Commit үе | Локал гаралт | GitHub Checks | Үр дүн |
|---|---|---|---|
| Яг заасан `Percent_Of`, тестгүй | [Checkstyle](results/pr2-1-checkstyle.txt) | [Улаан](https://github.com/mubabne/lab15-sqat/actions/runs/50223180114) | 6 хэв маягийн зөрчил |
| Зөвхөн нэр, хаалт, зай зассан | [JaCoCo](results/pr2-2-coverage.txt) | [Улаан](https://github.com/mubabne/lab15-sqat/actions/runs/50224454244) | Line 0.70 < 0.80 |
| Хувь тооцох тестүүд нэмсэн | [Ногоон](results/pr2-3-green.txt) | [Ногоон](https://github.com/mubabne/lab15-sqat/actions/runs/50260101846) | 27 тест, 0 failure, 100% line/branch |

Тусдаа commit-ууд: `a26a1b1` (Checkstyle улаан) → `dbaa4fd` (JaCoCo улаан) → `2392e99` (ногоон). Хоёр дахь commit зөвхөн хэв маягийг зассан; тест нэмээгүй.

```text
You have 6 Checkstyle violations.
Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
All coverage checks have been met.
BUILD SUCCESS
```

Эхний commit-ийн `validate` шатанд Checkstyle унасан тул `test`, `verify` шат болон JaCoCo эхлээгүй. Хэв маягийг зассан ч шинэ 3 мөрийг ажиллуулах тест байгаагүй тул 7/10 мөр буюу 70% болсон. Дараагийн тестүүд эерэг, 0, сөрөг, бутархай хувь болон b == 0 салааг шалгасан. Хоёр улаан үед merge нь required `build` check-ээр хаалттай байсан. Зассан хувилбарын ногоон CI болон self-review PR-д хадгалагдсан. PR ба branch-уудыг үнэлгээний түүх болгон хадгалсан.

## Дахин ажиллуулах

```bash
mvn -B clean verify
```

JDK 17, Maven шаардлагатай. `results/` нь тухайн commit үеийн бодит текстэн гаралт. Public `feature/percent` branch-ийн шинэ clone дээр мөн 27 тест, Checkstyle, хамралтын хаалга ногоон болсон: [гаралт](results/fresh-clone-verify.txt).

## Дүгнэлт

Review нь exception мессежийн дутуу assertion болон хуваалтын гэрээний тайлбарыг олсон. Эдгээрийг Checkstyle болон хамралтын ногоон шалгалт дангаараа бариагүй. Checkstyle нь нэршил, хаалт, операторын зайны зургаан зөрчлийг тогтмол илрүүлсэн. JaCoCo нь хэв маяг зөв болсон ч percentOf-ийн гурван мөр тестгүй байгааг 70% гэсэн хэмжилтээр харуулсан. Нэг удаад нэг хаалгыг зассан жижиг commit-ууд улаан шалтгаануудыг ялгахад тусалсан. Тест нэмсний дараах 27 ногоон тест ба 100% line coverage нь энэ багцын баталгаажуулалт боловч бүх боломжит алдаа байхгүй гэсэн баталгаа биш. Цаашдын төсөлд жижиг PR, шаардлагатай status check, үндэслэлтэй review-г хамт ашиглах нь ийм өөрчлөлтийг шалгахад тохиромжтой.
