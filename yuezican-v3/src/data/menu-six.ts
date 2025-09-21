export type DishItem = {
  id: number
  name: string
  description?: string
  calories?: number
  price?: number
  tags?: string[]
  picUrl?: string
}

// 依据 /Users/jhon/Downloads/s 中的六张图片创建的示例菜品数据
const dishes: DishItem[] = [
  {
    id: 1,
    name: '鲫鱼汤(暖身款)',
    description: '精选鲫鱼慢炖，汤浓味鲜，补气养血',
    calories: 320,
    price: 58,
    tags: ['暖身', '汤类'],
    picUrl: '/images/dishes/dish1.jpg'
  },
  {
    id: 2,
    name: '红枣山药粥',
    description: '山药细糯，红枣补气，适合坐月子',
    calories: 240,
    price: 28,
    tags: ['补气', '粥品'],
    picUrl: '/images/dishes/dish2.jpg'
  },
  {
    id: 3,
    name: '麻油鸡(小份)',
    description: '传统麻油鸡，温补不燥，辅助子宫恢复',
    calories: 520,
    price: 88,
    tags: ['补血', '热菜'],
    picUrl: '/images/dishes/dish3.jpg'
  },
  {
    id: 4,
    name: '清蒸鳕鱼',
    description: '清淡蛋白质补充，适合产后恢复',
    calories: 260,
    price: 48,
    tags: ['清淡', '海鲜'],
    picUrl: '/images/dishes/dish4.jpg'
  },
  {
    id: 5,
    name: '蒸南瓜糕',
    description: '软糯香甜，富含维生素',
    calories: 180,
    price: 18,
    tags: ['加餐', '甜品'],
    picUrl: '/images/dishes/dish5.jpg'
  },
  {
    id: 6,
    name: '时蔬拼盘',
    description: '清炒当季蔬菜，多种维生素',
    calories: 140,
    price: 22,
    tags: ['蔬菜', '清淡'],
    picUrl: '/images/dishes/dish6.jpg'
  }
]

export default dishes
