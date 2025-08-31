#!/bin/bash

# 生成用于OPPO发布的密钥库文件
# Generate keystore file for OPPO publishing

echo "正在生成APK签名用的密钥库文件..."
echo "Generating keystore file for APK signing..."

cd app

# 生成密钥库
keytool -genkey -v -keystore release-key.keystore -alias dragonball-radar -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=DragonBall Radar, OU=Watch Face, O=Developer, L=City, S=State, C=CN" \
    -storepass dragonball2025 -keypass dragonball2025

echo ""
echo "密钥库文件已生成: app/release-key.keystore"
echo "Keystore file generated: app/release-key.keystore"
echo ""
echo "构建发布版本APK命令:"
echo "Build release APK command:"
echo "  ./gradlew assembleRelease"
echo ""
echo "APK文件位置:"
echo "APK file location:"
echo "  app/build/outputs/apk/release/app-release.apk"