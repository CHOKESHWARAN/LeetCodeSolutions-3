from typing import List


class Solution:

  def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:
    is_on = [False] * 101

    for bulb in bulbs:
      is_on[bulb] = not is_on[bulb]

    result = []
    for i in range(1, 101):
      if is_on[i]:
        result.append(i)

    return result