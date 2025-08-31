# Dragon Ball Radar Watch Face for OPPO Watch

一个模仿七龙珠雷达的OPPO手表表盘，具有动画扫描效果和七颗龙珠显示。

## 功能特性

- 🎯 **雷达扫描动画**: 绿色扫描线持续旋转
- 🔮 **七颗龙珠**: 按顺序显示1-7星龙珠
- ⏰ **时间显示**: 绿色数字时间显示
- 📅 **日期显示**: 月/日格式
- 🌙 **省电模式**: 在环境模式下优化显示
- 📱 **OPPO优化**: 针对OPPO Watch矩形屏幕(320x360/402x476)优化

## 开发环境要求

- Android Studio Arctic Fox 或更新版本
- Android SDK API 30+ 
- Wear OS SDK
- Kotlin 支持

## 构建和安装

### 1. 在Android Studio中打开项目
```bash
File -> Open -> 选择此目录
```

### 2. 配置Wear OS模拟器或连接实体设备
- 启用开发者选项和USB调试
- 连接OPPO Watch到电脑

### 3. 构建并安装
```bash
./gradlew assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

### 4. 激活表盘
- 在手表上长按表盘
- 选择"Dragon Ball Radar"表盘

## 技术实现

### 核心组件
- `DragonBallRadarWatchFaceService`: 主要的表盘服务
- 雷达网格绘制
- 动画扫描线
- 龙珠位置计算和显示逻辑

### OPPO Watch适配
- 矩形屏幕优化 (320x360px / 402x476px)
- 完整屏幕填充配置
- 环境模式省电优化

### 动画系统
- 60fps扫描线旋转
- 龙珠显示/隐藏逻辑
- 平滑的颜色渐变效果

## 自定义选项

可以修改以下参数来调整表盘外观:

```kotlin
// 颜色配置
val radarBackground = "#001100"    // 深绿色背景
val radarGrid = "#00FF00"          // 亮绿色网格
val dragonBallColor = "#FF7F00"    // 橙色龙珠
val timeColor = "#00FF00"          // 绿色时间显示

// 动画速度
val sweepSpeed = 2f                // 扫描线速度

// 尺寸参数
val radarRadius = width / 2.5f     // 雷达半径
val ballRadius = 12f               // 龙珠半径
```

## 调试

使用 ADB 查看日志:
```bash
adb logcat | grep "DragonBallRadar"
```

## 问题解决

### 表盘不显示完整
- 检查 AndroidManifest.xml 中的矩形屏幕适配设置
- 确认使用了正确的屏幕尺寸参数

### 动画卡顿
- 在环境模式下动画会自动暂停以省电
- 检查绘制代码是否有性能问题

### 时间显示不正确
- 确认时区设置正确
- 检查Calendar对象的初始化

## 许可证

此项目仅供学习和个人使用。Dragon Ball是鸟山明的版权作品。