# Interview Stock Board XML

使用 Kotlin 與 Android XML View 開發的台股行情練習專案，資料來自臺灣證券交易所的公開 API。

## 功能

- 瀏覽上市股票的行情與交易資訊。
- 依股票代碼、收盤價、成交量等欄位排序，可選擇升序或降序。
- 查看個股價格、交易資訊及估值指標。

## 使用技術

- Kotlin、XML View、View Binding、RecyclerView
- Fragment、Navigation、ViewModel、Kotlin Coroutines
- Retrofit、Gson

## 執行方式

1. 使用 Android Studio 開啟專案，安裝 Android SDK 37 並同步 Gradle。
2. 選擇 Android 9（API 28）以上的模擬器或實體裝置，執行 `app`。
3. 行情資料需要網路連線；資料內容與更新時間依臺灣證券交易所 API 提供的資訊為準。

專案的 Gradle daemon 設定使用 Java 25，首次同步可能需要下載所需的 JDK 或其他依賴。

## 資料來源

[臺灣證券交易所 OpenAPI](https://openapi.twse.com.tw/)
