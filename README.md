# Use_MyBatis_App

- [Use\_MyBatis\_App](#use_mybatis_app)
  - [概要](#概要)
  - [gradleでjarにする](#gradleでjarにする)
  - [pom.xml](#pomxml)
  - [設定ファイルの取得/配置](#設定ファイルの取得配置)

## 概要

[Use_MyBatis](https://github.com/SampleUser0001/Use_MyBatis)をjar化して、Mavenでライブラリとして取り込む。

## gradleでjarにする

- [依存するライブラリを含むjarを生成する:cloud9_note:SampleUser0001](https://sampleuser0001.github.io/cloud9_note/Java/Gradle.html#%E4%BE%9D%E5%AD%98%E3%81%99%E3%82%8B%E3%83%A9%E3%82%A4%E3%83%96%E3%83%A9%E3%83%AA%E3%82%92%E5%90%AB%E3%82%80jar%E3%82%92%E7%94%9F%E6%88%90%E3%81%99%E3%82%8B)

## pom.xml

- [外部jarを取り込む:cloud9_note:SampleUser0001](https://sampleuser0001.github.io/cloud9_note/Java/Maven.html#%E5%A4%96%E9%83%A8jar%E3%82%92%E5%8F%96%E3%82%8A%E8%BE%BC%E3%82%80)

## 設定ファイルの取得/配置

``` bash
# 1. lib/usemybatis.jarが存在することを確認
ls lib/usemybatis.jar

# 2. 必要なディレクトリを作成
mkdir -p src/main/resources/database/mapper

# 3. jar内のリソースをプロジェクトにコピー
jar xf lib/usemybatis.jar mybatis-config.xml database/mapper/SampleMapper.xml

# 4. 抽出したファイルを適切な場所に配置
mv mybatis-config.xml src/main/resources/
mv database/mapper/SampleMapper.xml src/main/resources/database/mapper/

# 5. 一時ディレクトリを削除
rm -rf database

# 6. mybatis-config.xmlのmapperパスを修正（./を削除）
# <mapper resource="./database/mapper/SampleMapper.xml"/>
# ↓
# <mapper resource="database/mapper/SampleMapper.xml"/>

# 7. ビルドと実行
mvn clean compile exec:java

```