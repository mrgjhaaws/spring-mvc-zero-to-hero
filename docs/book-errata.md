# Book errata (Chapter 5)

Useful when teaching from the chapter. Page numbers are the printed ones.

| Page | Listing | Issue | This project |
|---|---|---|---|
| 211 | 5-9 | missing space: `ApplicationContextcontext` | - |
| 213-217 | 5-13, 5-17 | example starts with `Bike`, XML injects `car`; `<ref local>` was removed in the 4.0 schema | `ref="car"` |
| 218 | 5-19 | third book gets id 2 again | list of titles |
| 224-225 | 5-27, 5-28 | a `ResultSetExtractor` called per row from a `RowMapper` cannot group joined rows, so a book with 2 authors appears twice | one extractor for the whole result |
| 231 | 5-35 | caption says equivalent of 5-43; it is 5-34 | - |
| 248 | text | resolved path written as `/WEB-INF/jsp/`; the prefix is `/WEB-INF/views/` | - |
| 250 | 5-45 | package `bookStore` has wrong case; controller is scanned and also declared as a bean | scan only |
| 252 | 5-46 | form pre-fills title `Add Book :`, so it is never empty | empty form |
| 258 | 5-50 | `rejectValue("Title", ...)`: the field is `bookTitle` | `bookTitle` |
| 259 | 5-51 | `createBook` runs before the error check, then again: invalid data is saved and valid data twice | check first, save once |
| 259-260 | 5-51 | validator is never called, though the text says it is; text says setter injection, code uses a constructor | explicit `validate()` |
| 244 | text | `serverTme` should be `serverTime` | - |
