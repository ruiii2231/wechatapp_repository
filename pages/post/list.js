const app = getApp()

Page({
  data: {
    searchKeyword: '',
    currentTab: 'all',
    tabs: [
      { key: 'all', name: '全部' },
      { key: 'hot', name: '热门' },
      { key: 'new', name: '最新' }
    ],
    posts: []
  },

  onLoad: function () {
    this.loadPosts()
  },

  loadPosts: function () {
    let posts = [...app.globalData.posts]
    
    if (this.data.currentTab === 'hot') {
      posts.sort((a, b) => b.likes - a.likes)
    } else if (this.data.currentTab === 'new') {
      posts.sort((a, b) => new Date(b.time) - new Date(a.time))
    }

    if (this.data.searchKeyword) {
      const keyword = this.data.searchKeyword.toLowerCase()
      posts = posts.filter(post => 
        post.title.toLowerCase().includes(keyword) ||
        post.content.toLowerCase().includes(keyword) ||
        post.author.toLowerCase().includes(keyword)
      )
    }

    this.setData({ posts })
  },

  onSearchInput: function (e) {
    this.setData({ searchKeyword: e.detail.value })
    this.loadPosts()
  },

  switchTab: function (e) {
    const key = e.currentTarget.dataset.key
    this.setData({ currentTab: key })
    this.loadPosts()
  },

  goToDetail: function (e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({
      url: `/pages/post/detail?id=${id}`
    })
  },

  goToCreate: function () {
    wx.navigateTo({
      url: '/pages/post/create'
    })
  },

  goToHome: function () {
    wx.navigateTo({
      url: '/pages/index/index'
    })
  },

  goToMember: function () {
    wx.navigateTo({
      url: '/pages/member/index'
    })
  },

  goToCampus: function () {
    wx.navigateTo({
      url: '/pages/campus/index'
    })
  },

  goToOrder: function () {
    wx.navigateTo({
      url: '/pages/order/index'
    })
  },

  goToMine: function () {
    wx.navigateTo({
      url: '/pages/mine/index'
    })
  }
})
