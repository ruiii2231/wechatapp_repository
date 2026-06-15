const app = getApp()

Page({
  data: {
    title: '',
    content: '',
    author: ''
  },

  onTitleInput: function (e) {
    this.setData({ title: e.detail.value })
  },

  onContentInput: function (e) {
    this.setData({ content: e.detail.value })
  },

  onAuthorInput: function (e) {
    this.setData({ author: e.detail.value })
  },

  submitPost: function () {
    const { title, content, author } = this.data

    if (!title.trim()) {
      wx.showToast({
        title: '请输入标题',
        icon: 'none'
      })
      return
    }

    if (!content.trim()) {
      wx.showToast({
        title: '请输入内容',
        icon: 'none'
      })
      return
    }

    if (!author.trim()) {
      wx.showToast({
        title: '请输入作者昵称',
        icon: 'none'
      })
      return
    }

    const newPost = {
      id: Date.now(),
      title: title.trim(),
      content: content.trim(),
      author: author.trim(),
      avatar: '',
      time: new Date().toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit'
      }).replace(/\//g, '-'),
      comments: 0,
      likes: 0
    }

    app.globalData.posts.unshift(newPost)

    wx.showToast({
      title: '发布成功',
      icon: 'success'
    })

    setTimeout(() => {
      wx.navigateBack()
    }, 1500)
  }
})
