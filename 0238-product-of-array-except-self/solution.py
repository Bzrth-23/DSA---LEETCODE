class Solution:
    def productExceptSelf(self, nums: list[int]) -> list[int]:
        tot=1
        a=[0]*len(nums)
        zero=0
        zeroinx=-1
        for n in nums:
            if n==0:
                zero+=1
                if zero>1:
                    break
                zeroinx=nums.index(0)
            else:
                tot*=n
        if zero>1:
            return a
        elif zero==1:
            a[zeroinx]=tot
            return a
        else:
            for i in range(len(nums)):
                a[i]=round(tot/nums[i])
        return a
            
            

