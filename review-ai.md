# PR #1 — AI review

AI: Claude Opus 5.5 (`claude-opus-5-5`, бодит modelUsage). Огноо: 2026-12-18, Asia/Ulaanbaatar. Хэрэгсэл, delegate ашиглаагүй тусдаа дуудлага. Энэ нь AI-ийн review; хүний review хийсэн гэж тэмдэглээгүй.

PR: https://github.com/mubabne/lab15-sqat/pull/1

## Бүтэн prompt

```text
Review this real educational Calculator PR using the six checklist areas below. Return concrete findings or questions with file and new-line numbers, severity, and reason. Separate confirmed defects, missing regression checks, clarifications and optional improvements. Do not invent requirements: the task asks for int multiply, int divide, rejection of divisor zero, and Java truncating division such as divide(-7,2)=-3. Integer overflow policy is unspecified. Current mvn verify passes 20 tests, zero Checkstyle violations and 100% line coverage. Do not call tools or delegate. Write concise natural Mongolian.

CHECKLIST
# Лаб 15 — Code review checklist (F.CSA313)

PR бүрийг доорх 6 чиглэлээр шалгаж, олдвор бүрээ PR-ын мөрөнд (inline) сэтгэгдэл болгон бичнэ.
"LGTM" гэж бичихийн өмнө бүх хэсгийг үнэхээр шалгасан байх ёстой!

## 1. Зөв байдал (Correctness)

- [ ] Код нь PR-ын тайлбарт бичсэн зорилгоо биелүүлж байна уу?
- [ ] Хязгаарын утгууд (0, сөрөг тоо, хамгийн их/бага) зөв ажиллах уу? (Лекц 8: BVA)
- [ ] Онцгой тохиолдол (хуваарь 0, null, хоосон утга) зохицуулагдсан уу?
- [ ] Off-by-one (>, >= андуурах) алдаа байна уу? (Лаб 9-ийн letterGrade-ийн алдааг сана!)

## 2. Тестүүд (Tests)

- [ ] Шинэ код бүр тесттэй ирсэн үү?
- [ ] Тестүүд утга шалгадаг уу, эсвэл зөвхөн "ажиллаж байна" гэж шалгадаг уу? (Лаб 11: сул тест)
- [ ] Алдааны замыг (exception) тестэлсэн үү?
- [ ] Тестийн нэр юуг шалгаж буйгаа хэлж чадаж байна уу?

## 3. Уншигдах байдал (Readability)

- [ ] Нэршил утгаа илэрхийлж байна уу? (x, temp, data биш)
- [ ] Функц нэг л зүйл хийж байна уу? Хэт урт функц байна уу?
- [ ] "Яагаад" гэдгийг тайлбарласан сэтгэгдэл хэрэгтэй газар байна уу?
- [ ] Давхардсан код байна уу?

## 4. Аюулгүй байдал (Security)

- [ ] Гаднаас ирсэн утгыг шалгалгүй ашигласан газар байна уу?
- [ ] Нууц үг, түлхүүр, токен код дотор хатуу бичигдсэн үү?
- [ ] Алдааны мэдээлэл дотоод бүтцийг задруулж байна уу?

## 5. Дизайн (Design)

- [ ] Энэ өөрчлөлт зөв газраа (зөв класс, зөв модуль) орсон уу?
- [ ] Шаардлагагүй нийтийн (public) гишүүн нэмэгдсэн үү?
- [ ] Ирээдүйд өргөтгөхөд саад болох шийдэл байна уу?

## 6. Процесс (Process)

- [ ] PR жижиг үү? (200 мөрөөс бага байвал сайн)
- [ ] PR-ын тайлбар "юу + яагаад + хэрхэн тестэлсэн" гурвыг агуулсан уу?
- [ ] Commit-ын мессежүүд утга илэрхийлж байна уу?
- [ ] CI ногоон уу? (Улаан CI-тай PR-ыг review хийхгүй!)

---

**Санамж:** Судалгаагаар review-ийн олдворын ~25% нь худал дохио байдаг.
Олдвор бүрээ "Энэ үнэхээр асуудал мөн үү?" гэж өөрөөсөө нэг удаа асууж байж бич.
Гэхдээ эргэлзсэн зүйлээ асуулт хэлбэрээр бичихэд буруудахгүй:
"Энд score = 60 үед юу болох вэ?" гэх мэт.


DIFF
diff --git a/src/main/java/mn/edu/must/sqat/Calculator.java b/src/main/java/mn/edu/must/sqat/Calculator.java
index 34ff537..09815f0 100644
--- a/src/main/java/mn/edu/must/sqat/Calculator.java
+++ b/src/main/java/mn/edu/must/sqat/Calculator.java
@@ -18,8 +18,16 @@ public final class Calculator {
         return a - b;
     }
 
-    // TODO (PR #1): multiply(int a, int b) нэмэх
+    /** Хоёр тооны үржвэр. */
+    public int multiply(int a, int b) {
+        return a * b;
+    }
 
-    // TODO (PR #1): divide(int a, int b) нэмэх
-    //   - b == 0 үед IllegalArgumentException("0-д хуваах боломжгүй") шидэх
+    /** Хоёр тооны бүхэл хуваалт. */
+    public int divide(int a, int b) {
+        if (b == 0) {
+            throw new IllegalArgumentException("0-д хуваах боломжгүй");
+        }
+        return a / b;
+    }
 }
diff --git a/src/test/java/mn/edu/must/sqat/CalculatorTest.java b/src/test/java/mn/edu/must/sqat/CalculatorTest.java
index 85c9fc1..36d2e45 100644
--- a/src/test/java/mn/edu/must/sqat/CalculatorTest.java
+++ b/src/test/java/mn/edu/must/sqat/CalculatorTest.java
@@ -1,9 +1,13 @@
 package mn.edu.must.sqat;
 
 import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertThrows;
 
 import org.junit.jupiter.api.DisplayName;
 import org.junit.jupiter.api.Test;
+import org.junit.jupiter.params.ParameterizedTest;
+import org.junit.jupiter.params.provider.CsvSource;
+import org.junit.jupiter.params.provider.ValueSource;
 
 class CalculatorTest {
 
@@ -33,7 +37,36 @@ class CalculatorTest {
         assertEquals(-4, calc.subtract(3, 7));
     }
 
-    // TODO (PR #1): multiply, divide-ын тестүүд нэмэх
-    //   - divide(10, 2) == 5
-    //   - divide(x, 0) -> IllegalArgumentException (assertThrows)
+    @ParameterizedTest
+    @CsvSource({
+        "2, 3, 6",
+        "0, 9, 0",
+        "-2, 3, -6",
+        "-2, -3, 6",
+        "2147483647, 1, 2147483647",
+        "-2147483648, 1, -2147483648"
+    })
+    void multiplyReturnsProduct(int a, int b, int expected) {
+        assertEquals(expected, calc.multiply(a, b));
+    }
+
+    @ParameterizedTest
+    @CsvSource({
+        "10, 2, 5",
+        "-7, 2, -3",
+        "7, -2, -3",
+        "-7, -2, 3",
+        "0, 3, 0",
+        "2147483647, 1, 2147483647",
+        "-2147483648, 1, -2147483648"
+    })
+    void divideReturnsTruncatedQuotient(int a, int b, int expected) {
+        assertEquals(expected, calc.divide(a, b));
+    }
+
+    @ParameterizedTest
+    @ValueSource(ints = {-1, 0, 1})
+    void divideByZeroThrows(int numerator) {
+        assertThrows(IllegalArgumentException.class, () -> calc.divide(numerator, 0));
+    }
 }

```

## Түүхий хариу

# PR #1 review: `multiply` ба `divide`

**Дүгнэлт:** Даалгаврын шаардлагад тулгуурласан **батлагдсан алдаа олдсонгүй**. `multiply`, `divide`, 0-д хуваахыг татгалзах, `divide(-7,2) = -3` гэсэн тайрах хуваалт бүгд зөв хийгдсэн. Доорх асуултууд хариулт авсны дараа approve хийхэд болно.

## 1. Батлагдсан алдаа

Байхгүй. Шалгасан зүйлс:
- `Calculator.java:28` дээрх `b == 0` шалгалт зөв. `>=` гэх мэт off-by-one алдаа байхгүй.
- `Calculator.java:31` дээрх `a / b` нь Java-гийн тэг рүү тайрах хуваалт. `-7/2 = -3` тест (`CalculatorTest.java:56`) үүнийг floor хуваалтаас (-4) ялгаж баталж байна.
- `b == 0` ба `b != 0` хоёр салаа хоёулаа тестээр хамрагдсан.

## 2. Дутуу регрессийн шалгалт

| Байршил | Ноцтой байдал | Олдвор |
|---|---|---|
| `CalculatorTest.java:70` | Бага | `assertThrows` зөвхөн exception-ий төрлийг шалгаж байна. Анхны TODO-д `"0-д хуваах боломжгүй"` гэсэн мессеж заасан тул мессежийг бас шалгах нь зүйтэй: `var ex = assertThrows(...); assertEquals("0-д хуваах боломжгүй", ex.getMessage());`. Ингэвэл мессеж санамсаргүй өөрчлөгдөхөд тест барина. |

Тэмдэглэл: `CalculatorTest.java:46-47` ба `:60-61` дээрх MAX/MIN тестүүд 1-ээр үржүүлж, хуваадаг. Иймээс хил дээрх утгыг дамжуулж байгаа ч overflow-ийн хилийг шалгахгүй. Overflow-ийн бодлого тодорхойгүй тул үүнийг алдаа гэж тооцохгүй, доорх асуулттай холбоотой.

## 3. Тодруулах асуулт

| Байршил | Асуулт |
|---|---|
| `Calculator.java:23` | `multiply(Integer.MAX_VALUE, 2)` дуудвал `-2` болж чимээгүй wrap хийнэ. Энэ хүлээгдэж буй үр дүн үү? Эсвэл `Math.multiplyExact` ашиглаж exception шидэх ёстой юу? |
| `Calculator.java:31` | `divide(Integer.MIN_VALUE, -1)` дуудвал `Integer.MIN_VALUE` буцна (overflow). Энэ тохиолдолд ямар үр дүн хүлээж байна вэ? |
| Процесс | PR-ын тайлбар ("юу + яагаад + хэрхэн тестэлсэн") болон commit мессежүүд diff-д харагдахгүй байна. Хоёуланг нь хуваалцаж өгөх үү? |

Overflow-ийн бодлогыг wrap гэж шийдвэл одоогийн код зөв. Энэ шийдвэрийг баримтжуулах нэг тест нэмэхийг санал болгоно.

## 4. Сонголтот сайжруулалт (nit)

- **`Calculator.java:26`**: Javadoc-д "тэг рүү тайрна" гэдгийг болон `@throws IllegalArgumentException b == 0 үед` гэж нэмбэл сайн. Ингэвэл хэрэглэгч кодыг уншилгүйгээр зан төлөвийг нь мэднэ.
- **`CalculatorTest.java:40, 53, 67`**: Файлд `DisplayName` import хийгдсэн (`:6`) байгаа ч шинэ тестүүдэд ашиглаагүй байна. `@ParameterizedTest(name = "{0} / {1} = {2}")` гэж бичвэл тайланд аль тохиолдол унасан нь шууд харагдана.

## Checklist-ийн бусад хэсэг: асуудалгүй

- **Аюулгүй байдал:** гаднаас ирэх оролт, нууц түлхүүр байхгүй. Алдааны мессеж дотоод бүтцийг задруулахгүй.
- **Дизайн:** `add`/`subtract`-тай нэг загвартай. `public` гишүүд нь шаардлагын дагуу нэмэгдсэн. Илүүдэл гишүүн байхгүй.
- **Уншигдах байдал:** нэршил тодорхой, давхардал байхгүй, функц бүр нэг л ажил хийж байна.
- **Процесс:** PR жижиг (~45 мөр). CI ногоон: 20 тест, Checkstyle 0 зөрчил, line coverage 100%.

## Codex-ийн шүүлт

| Олдвор | Шийдвэр | Үндэслэл |
|---|---|---|
| Exception-ийн мессежийг шалгах | Хүлээн авсан, assertion нэмсэн | Starter TODO нь яг Монгол мессеж заасан. Төрөл дангаар шалгах нь мессежийн өөрчлөлтийг барихгүй. |
| Хуваалтын Javadoc | Хүлээн авсан, тайлбар нэмсэн | Тэг рүү таслах ба 0 хуваарийн гэрээг API дээр тодруулсан. |
| Үржвэрийн overflow, MIN_VALUE / -1 | Кодын алдаа гэж үзээгүй | Даалгавар overflow-д шинэ exception шаардаагүй. Одоогийн add/subtract шиг Java int үйлдлийг хадгална; шаардлагагүй Math.multiplyExact бодлого нэмэхгүй. |
| PR тайлбар, commit-ийн мэдээлэл diff-д алга | Тусдаа нотолгоогоор хариулсан | PR #1-ийн тайлбар юу/яагаад/хэрхэн гэсэн 6 өгүүлбэртэй; GitHub-ийн PR болон Checks дээр түүх нь бий. |
| Шинэ параметрийн DisplayName | Сонголтот | Import нь хуучин тестүүдэд ашиглагдсан тул unused import алдаа биш. Параметрийн нэрийг сайжруулах нь зөв ч шаардлагатай кодын засвар биш. |

PR 10:52:14 цагт нээгдсэнээс хойш 11:52:57 цагт Codex-ийн тусламжтай solo self-review хийж, 2 inline олдвор бичсэн. Хамтрагч оролцоогүй. AI-ийн санал бүрийн шийдвэр review сэтгэгдэлд бий; хүлээн авсан хоёр саналыг код, тестэд тусгасан.
