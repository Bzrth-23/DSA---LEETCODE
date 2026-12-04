class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        r=c=0
        ans=[]
        while(r<len(mat) and c<len(mat[0])):
            ans.append(mat[r][c])
            if r<0 and r<len(mat):
                r=0
            if c<0 and c<len(mat[0]):
                c=0
            if r==len(mat):
                r-=1
                c+=2
            if c==len(mat[0]):
                r+=2
                c-=1

            if(r+c)%2==0:
                if c==len(mat[0])-1:
                    r+=1
                elif r==0:
                    c+=1
                else:
                    r-=1
                    c+=1
            else :
                if r==len(mat)-1:
                    c+=1
                elif c==0:
                    r+=1
                else:
                    c-=1
                    r+=1

        return ans
            
        
