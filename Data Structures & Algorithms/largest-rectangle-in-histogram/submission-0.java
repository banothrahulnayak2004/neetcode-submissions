class Solution {
public int largestRectangleArea(int[] heights){
int n=heights.length;
int[] st=new int[n+1];
int top=-1;
int max=0;
for(int i=0;i<=n;i++){
int cur=i==n?0:heights[i];
while(top!=-1&&cur<heights[st[top]]){
int h=heights[st[top--]];
int left=top==-1?-1:st[top];
max=Math.max(max,h*(i-left-1));
}
st[++top]=i;
}
return max;
}
}