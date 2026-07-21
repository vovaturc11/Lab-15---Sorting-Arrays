/********************************************
*	AUTHOR:	Volodymyr Turchanskyi
* COLLABORATORS: none
*	COURSE:	CS 111 Intro to CS 1 - Java
*	LAST MODIFIED: July 21, 2026
********************************************/

/********************************************
*	ArrayMethods
*********************************************
*	PROGRAM DESCRIPTION:
*	Collection of useful methods for int arrays.
*********************************************
*	ALGORITHM:
*	Start at the first array index.
*	Search from the current index to the end for the smallest value.
*	Store the index of the smallest value.
*	Swap the smallest value with the value at the current index.
*	Move to the next index.
*	Repeat until the array is sorted.
*********************************************

/* UML CLASS DIAGRAM:
-----------------------------------------
ArrayMethods
-----------------------------------------
-----------------------------------------
+ arrayString(array : int[]) : String //static
+ swap(array : int[], a : int, b : int) : void //static
+ indexOfMin(array : int[], startIndex : int) : int //static
+ reverse(array : int[]) : void //static
+ selectionSort(array : int[]) : void //static
-----------------------------------------
*/

public class ArrayMethods
{
  /** DESCRIPTION: Returns the array values as a formatted String. */
  public static String arrayString(int[] a)
  {
    String result = "{ ";
    for (int i = 0; i < a.length; i++)
    {
      result += a[i];
      if (i < a.length - 1)
      {
        result += ", ";
      }
    }
    result += " }";
    return result;
  }
  
  /** DESCRIPTION: Swaps two values in an integer array. */
  public static void swap(int[] array, int a, int b)
  {
    int temporary = array[a];
    array[a] = array[b];
    array[b] = temporary;
  }
	
	/** DESCRIPTION: Returns the index of the smallest value starting at a given index. */
  public static int indexOfMin(int[] array, int startIndex)
  {
    int smallestIndex = startIndex;
    for (int i = startIndex + 1; i < array.length; i++)
    {
      if (array[i] < array[smallestIndex])
      {
        smallestIndex = i;
      }
    }
    return smallestIndex;
  }

	/** DESCRIPTION: Reverses the order of values in an integer array. */
  public static void reverse(int[] array)
  {
    for (int i = 0; i < array.length / 2; i++)
    {
      int oppositeIndex = array.length - 1 - i;
      swap(array, i, oppositeIndex);
    }
  }

	/** DESCRIPTION: Sorts an integer array from smallest to largest. */
  public static void selectionSort(int[] array)
  {
    for (int i = 0; i < array.length - 1; i++)
    {
      int smallestIndex = indexOfMin(array, i);
      swap(array, i, smallestIndex);
    }
  }

}
