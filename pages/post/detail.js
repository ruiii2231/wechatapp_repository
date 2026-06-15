const app = getApp()

Page({
  data: {
    postId: null,
    post: null,
    comments: [],
    commentText: '',
    isLiked: false
  },

  onLoad: function (options) {
    if (options.id) {
      this.setData({ postId: parseInt(options.id) })
      this.loadPost()
      this.loadComments()
    }
  },

  loadPost: function () {
    const post = app.globalData.posts.find(p => p.id === this.data.postId)
    this.setData({ post })
  },

  loadComments: function () {
    const comments = app.globalData.comments.filter(c => c.postId === this.data.postId)
    this.setData({ comments })
  },

  toggleLike: function () {
    const isLiked = !this.data.isLiked
    const post = { ...this.data.post }
    post.likes += isLiked ? 1 : -1
    
    this.setData({ 
      isLiked, 
      post 
    })
  },

  onCommentInput: function (e) {
    this.setData({ commentText: e.detail.value })
  },

  submitComment: function () {
    if (!this.data.commentText.trim()) {
      wx.showToast({
        title: '请输入评论内容',
        icon: 'none'
      })
      return
    }

    const newComment = {
      id: Date.now(),
      postId: this.data.postId,
      content: this.data.commentText,
      author: '当前用户',
      time: new Date().toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit'
      }).replace(/\//g, '-')
    }

    app.globalData.comments.push(newComment)
    
    const post = { ...this.data.post }
    post.comments += 1

    this.setData({
      comments: [...this.data.comments, newComment],
      commentText: '',
      post
    })

    wx.showToast({
      title: '评论成功',
      icon: 'success'
    })
  }
})
