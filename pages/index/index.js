Page({
  data: {
    searchKeyword: '',
    currentTab: 'products',
    tabs: [
      { key: 'products', name: '商品' },
      { key: 'stores', name: '商家' },
      { key: 'license', name: '证照' },
      { key: 'search', name: '搜索' }
    ],
    currentCategory: 1,
    categories: [
      { id: 1, name: '每日特价!' },
      { id: 2, name: '粉面菜蛋系列' },
      { id: 3, name: '冰镇饮料' },
      { id: 4, name: '零食' },
      { id: 5, name: '养生小角落' },
      { id: 6, name: '蛋白质系列' },
      { id: 7, name: '服务' },
      { id: 8, name: '生活用品' },
      { id: 9, name: '特惠套餐' },
      { id: 10, name: '高人拉面系列' },
      { id: 11, name: '软糖系列' },
      { id: 12, name: '干吃面系列' },
      { id: 13, name: 'Yes!宽粉' },
      { id: 14, name: 'Plus版系列' },
      { id: 15, name: '520惊喜' }
    ],
    products: []
  },

  onLoad: function () {
    this.loadProducts()
  },

  loadProducts: function () {
    const products = [
      { id: 1, name: '脆笋魔芋', spec: '18g', sold: 43, stock: 3, price: 1, category: 1 },
      { id: 2, name: '鑫大中金针菇烧烤味', spec: '25g', sold: 17, stock: 2, price: 1, category: 1 },
      { id: 3, name: '诱惑酸麻味', spec: '', sold: 0, stock: 3, price: 6.5, category: 2 },
      { id: 4, name: '原味冰杨梅汁饮料', spec: '268ml', sold: 1, stock: 1, price: 5, category: 3 },
      { id: 5, name: '乐事薯片原味', spec: '75g', sold: 28, stock: 5, price: 8, category: 4 },
      { id: 6, name: '奥利奥饼干', spec: '97g', sold: 15, stock: 8, price: 6, category: 4 },
      { id: 7, name: '农夫山泉矿泉水', spec: '550ml', sold: 100, stock: 20, price: 2, category: 3 },
      { id: 8, name: '康师傅冰红茶', spec: '500ml', sold: 65, stock: 15, price: 3.5, category: 3 }
    ]

    let filtered = products
    if (this.data.searchKeyword) {
      const keyword = this.data.searchKeyword.toLowerCase()
      filtered = filtered.filter(p => p.name.toLowerCase().includes(keyword))
    }

    this.setData({ products: filtered })
  },

  onSearchInput: function (e) {
    this.setData({ searchKeyword: e.detail.value })
    this.loadProducts()
  },

  switchTab: function (e) {
    const key = e.currentTarget.dataset.key
    this.setData({ currentTab: key })
  },

  selectCategory: function (e) {
    const id = parseInt(e.currentTarget.dataset.id)
    this.setData({ currentCategory: id })
  },

  addToCart: function () {
    wx.showToast({
      title: '已添加到购物车',
      icon: 'success'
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
  },

  get currentCategoryName() {
    const cat = this.data.categories.find(c => c.id === this.data.currentCategory)
    return cat ? cat.name : ''
  }
})
