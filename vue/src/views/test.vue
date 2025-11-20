<template>
<div>
<h3>这是父组件</h3>
<son><span>实践slot</span></son>
<son>
  <template slot="myslot">
    <div>
      实践具名slot
    </div>
  </template>
</son>
</div>
</template>

<template>
  <div>
    <h4>这是子组件</h4>
    <input type="text" placeholder="请输入">
    <slot></slot>
    <slot name="myslot"></slot>
  </div>
</template>