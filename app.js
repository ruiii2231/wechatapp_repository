App({
  onLaunch: function () {
    console.log('讨论论坛小程序启动')
  },
  globalData: {
    userInfo: null,
    posts: [
      {
        id: 1,
        title: '欢迎来到讨论论坛',
        content: '这是一个简易的讨论论坛小程序，大家可以在这里分享想法、交流经验。欢迎积极发帖讨论！',
        author: '管理员',
        avatar: '',
        time: '2024-01-15 10:30',
        comments: 12,
        likes: 45
      },
      {
        id: 2,
        title: 'Java学习心得分享',
        content: '作为一名Java开发实习生，我想分享一下我的学习心得。首先，基础很重要，要掌握好Java的核心概念...',
        author: '小明',
        avatar: '',
        time: '2024-01-14 15:20',
        comments: 8,
        likes: 32
      },
      {
        id: 3,
        title: '微信小程序开发入门',
        content: '最近开始学习微信小程序开发，感觉上手还是比较快的。Taro框架确实很方便，可以一套代码多端运行...',
        author: '开发者小王',
        avatar: '',
        time: '2024-01-13 09:15',
        comments: 15,
        likes: 56
      },
      {
        id: 4,
        title: 'Spring Boot框架使用总结',
        content: '公司项目使用Spring Boot已经有一段时间了，总结一下使用经验：自动配置真的很方便，但也要注意...',
        author: '后端工程师',
        avatar: '',
        time: '2024-01-12 14:40',
        comments: 23,
        likes: 89
      },
      {
        id: 5,
        title: '前端框架对比：Vue vs React',
        content: '最近在学习前端，想请教一下大家Vue和React哪个更好学？各自的优缺点是什么？',
        author: '前端小白',
        avatar: '',
        time: '2024-01-11 11:00',
        comments: 31,
        likes: 67
      }
    ],
    comments: [
      {
        id: 1,
        postId: 1,
        content: '支持！希望论坛越办越好',
        author: '用户A',
        time: '2024-01-15 11:00'
      },
      {
        id: 2,
        postId: 1,
        content: '终于有自己的论坛了，太棒了',
        author: '用户B',
        time: '2024-01-15 11:30'
      },
      {
        id: 3,
        postId: 2,
        content: '感谢分享！我也是Java实习生，一起加油！',
        author: 'Java新手',
        time: '2024-01-14 16:00'
      }
    ]
  }
})
