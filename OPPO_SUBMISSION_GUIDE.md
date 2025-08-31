# OPPO应用商店提交指南

## 📱 构建发布版本

### 1. 生成密钥库文件
```bash
cd /storage/emulated/0/codebase/dragon-ball-surface-for-watch
./generate_keystore.sh
```

### 2. 构建发布APK
```bash
./gradlew assembleRelease
```
发布APK位置: `app/build/outputs/apk/release/app-release.apk`

## 📋 OPPO商店提交材料清单

### 应用基本信息
- **应用名称**: Dragon Ball Radar Watch Face / 龙珠雷达表盘
- **应用包名**: com.dragonball.radar.watchface
- **版本号**: 1.0.0 (versionCode: 1)
- **应用分类**: 工具 > 桌面美化 > 表盘
- **目标设备**: OPPO Watch 系列

### 应用描述 (中文)
```
🔮 龙珠雷达表盘 - 经典动漫元素重现

将经典动漫《龙珠》中的龙珠雷达完美复刻到你的OPPO手表上！

✨ 主要特色:
• 🎯 动态雷达扫描 - 绿色扫描线持续旋转动画
• 🔮 七颗龙珠显示 - 1-7星龙珠随扫描出现
• ⏰ 清晰时间显示 - 绿色数字时钟
• 📅 日期信息 - 月/日格式显示
• 🌙 省电优化 - 环境模式下自动节能
• 📱 OPPO优化 - 专为OPPO Watch矩形屏幕优化

🎮 使用体验:
雷达界面采用经典的绿色配色方案，扫描线匀速旋转，当扫描线经过时龙珠会短暂显示，完美还原了动漫中的雷达效果。时间信息以数字形式显示在雷达下方，保证实用性的同时不影响整体美观。

⚡ 技术特性:
• 流畅60FPS动画
• 智能省电模式
• 完美适配OPPO Watch矩形显示屏
• 无广告，纯净体验

适用设备: OPPO Watch、OPPO Watch 2、OPPO Watch 3 Pro、OPPO Watch 4 Pro

让我们一起收集七颗龙珠，实现愿望吧！🐉
```

### 应用描述 (英文)
```
🔮 Dragon Ball Radar Watch Face - Classic Anime Element Revival

Perfectly recreate the iconic Dragon Ball radar from the classic anime on your OPPO Watch!

✨ Key Features:
• 🎯 Dynamic Radar Scanning - Continuous green sweep line animation
• 🔮 Seven Dragon Balls - 1-7 star balls appear with radar sweep
• ⏰ Clear Time Display - Green digital clock
• 📅 Date Information - Month/Day format display
• 🌙 Power Optimization - Auto power saving in ambient mode
• 📱 OPPO Optimized - Specially optimized for OPPO Watch rectangular screen

🎮 User Experience:
The radar interface uses the classic green color scheme with a uniformly rotating sweep line. Dragon Balls briefly appear when the sweep line passes over them, perfectly recreating the radar effect from the anime. Time information is displayed digitally below the radar, ensuring practicality while maintaining overall aesthetics.

⚡ Technical Features:
• Smooth 60FPS animation
• Intelligent power saving mode
• Perfect adaptation to OPPO Watch rectangular display
• Ad-free, pure experience

Compatible Devices: OPPO Watch, OPPO Watch 2, OPPO Watch 3 Pro, OPPO Watch 4 Pro

Let's collect all seven Dragon Balls and make our wishes come true! 🐉
```

### 应用关键词
- 龙珠, Dragon Ball, 表盘, Watch Face, 动漫, Anime, 雷达, Radar, OPPO Watch, 智能手表

### 应用截图要求 (需要准备)
1. **OPPO Watch主界面截图** (320x360px 或 402x476px)
2. **雷达扫描动画截图** (展示扫描线效果)
3. **龙珠显示截图** (显示1-7星龙珠)
4. **时间显示截图** (展示时间和日期)
5. **省电模式截图** (环境模式显示效果)

### 应用图标
- **尺寸**: 512x512px
- **格式**: PNG
- **内容**: 龙珠雷达主题图标

### 隐私权限说明
```
本应用为表盘应用，仅需要以下权限:
• WAKE_LOCK - 保持屏幕唤醒显示时间
• PROVIDE_BACKGROUND - 环境模式背景显示

不收集任何个人信息，不访问网络，完全本地运行。
```

## 🚀 OPPO开发者后台操作步骤

### 1. 登录OPPO开发者后台
访问: https://developers.oppomobile.com/

### 2. 创建新应用
- 点击"应用管理" > "创建应用"
- 选择"智能穿戴设备应用"
- 填写基本信息

### 3. 上传APK
- 选择"版本管理" > "测试版本"
- 上传 `app-release.apk`
- 填写版本说明

### 4. 完善应用信息
- 应用介绍: 复制上面的中文描述
- 应用截图: 上传5张截图
- 应用图标: 上传512x512图标
- 分类标签: 选择相应分类

### 5. 提交审核
- 检查所有信息无误
- 点击"提交审核"
- 等待OPPO审核团队审核

## ⏱️ 审核时间预期
- **内测版本**: 1-2个工作日
- **正式版本**: 3-5个工作日

## 📞 联系支持
如有问题可联系: devservice@oppo.com

---

## 🔧 本地测试说明

在提交前，建议先在本地或OPPO Watch设备上测试:

### 安装测试版本
```bash
# 连接OPPO Watch到电脑
adb devices

# 安装APK
adb install app/build/outputs/apk/release/app-release.apk

# 在手表上激活表盘
# 长按表盘 -> 选择"Dragon Ball Radar"
```

### 测试检查列表
- [ ] 雷达动画正常运行
- [ ] 七颗龙珠正确显示
- [ ] 时间显示准确
- [ ] 省电模式工作正常
- [ ] 矩形屏幕适配良好
- [ ] 无崩溃或卡顿现象