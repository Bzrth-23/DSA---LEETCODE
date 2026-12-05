class Solution:
    def minCost(self, colors: str, neededTime: list[int]) -> int:
        ans=0
        curr=0
        for i in range(len(colors)):
            if i==0 or colors[i]!=colors[i-1]:
                curr=neededTime[i]
            else:
                if(curr<neededTime[i]):
                    ans+=curr
                    curr=neededTime[i]
                else :
                    ans+=neededTime[i]
        return ans
