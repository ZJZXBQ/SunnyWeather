package com.example.sunnyweather

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
//需要 Context：
//1. 系统资源访问的"通行证"
//Context 是应用与 Android 系统交互的桥梁。系统需要知道："是哪个应用在请求这个操作？"
// 没有 Context，系统不知道你是谁，无法分配资源
//Toast.makeText(context, "消息", Toast.LENGTH_SHORT).show()

//2. 应用身份标识
//每个应用都有唯一的包名、用户ID、权限信息，这些都通过 Context 来标识：
// 获取应用信息
//val packageName = context.packageName
//val appInfo = context.applicationInfo
//val resources = context.resources

//3. 不同类型的 Context 及其作用范围
//Context 类型	生命周期	使用场景
//Application	应用整个生命周期	全局操作、数据库、网络请求
//Activity	Activity 生命周期	UI 相关、启动 Activity、对话框
//Service	Service 生命周期	后台任务、绑定服务

//启动 Activity - 需要任务栈信息
//kotlin
//val intent = Intent(context, DetailActivity::class.java)
//context.startActivity(intent)
//// 系统需要知道从哪个 Activity 启动，以便管理返回栈

//发送广播 - 需要发送者身份
//kotlin
//val intent = Intent("MY_ACTION")
//context.sendBroadcast(intent)
//// 系统需要知道谁发送的广播，用于权限验证和消息路由

//数据库操作 - 需要应用数据路径
//kotlin
//val db = SQLiteDatabase.openOrCreateDatabase(
//    context.getDatabasePath("my.db"),
//    null
//)
//// 每个应用的数据目录是隔离的，需要 Context 来定位

//通知 - 需要应用标识
//kotlin
//val notification = NotificationCompat.Builder(context, "channel_id")
//    .setContentTitle("标题")
//    .build()
//// 系统需要知道哪个应用在显示通知，用于管理和权限验证

//5. 设计哲学：安全与隔离
//Android 的沙箱机制要求应用之间相互隔离：
//
//kotlin
//// 应用 A 不能直接访问应用 B 的资源
//val otherAppResource = context.getResourcesForApplication("com.other.app") // 需要特殊权限
//
// Context 确保了：
// - 资源访问的安全性
// - 数据隔离
// - 权限控制
class SunnyWeatherApplication : Application() {

    companion object {
        @SuppressLint("StaticFieldLeak")//获取的是Application的Context,不存在内存泄漏的风险
        lateinit var context: Context
        const val TOKEN = "nFdMBnJiFGgGMsbh"
    }

    override fun onCreate() {
        super.onCreate()
        context = applicationContext
    }
}