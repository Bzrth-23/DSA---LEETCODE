class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        lst=[]
        di={}
        for i in range(len(nums)):
            if (target-nums[i]) in di:
                lst.append(di.get(target-nums[i]))
                lst.append(i)
                break
            else :
                di[nums[i]]=i
        return lst
