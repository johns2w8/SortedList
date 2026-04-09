 import java.util.ArrayList;

    public class SortedList
    {
        private ArrayList<String> list;

        public SortedList()
        {
            list = new ArrayList<>();
        }

        // Add a string in sorted order
        public void add(String value)
        {
            int index = binarySearch(value);
            list.add(index, value);
        }

//        public static void main(String[] args)
//        {
//            SortedList sortedList = new SortedList();
//            sortedList.add("banana");
//            sortedList.add("apple");
//            sortedList.add("cherry");
//            sortedList.add("apple");
//            System.out.println(sortedList);
//            System.out.println(sortedList.search("apple"));
//            System.out.println(sortedList.search("grape"));
//        }

        public int binarySearch(String target)
        {
            int low = 0;
            int high = list.size() - 1;

            while (low <= high)
            {
                int mid = (low + high) / 2;

                String midVal = list.get(mid);

                int comparison = target.compareTo(midVal);

                if (comparison == 0)
                {
                    return mid; // found
                }
                else if (comparison < 0)
                {
                    high = mid - 1;
                }
                else
                {
                    low = mid + 1;
                }
            }

            // NOT FOUND → return insertion point
            return low;
        }

        // Search method (uses binary search)
        public String search(String target)
        {
            // TO DO:
            // Use binarySearch()
            // If found → return message with index
            // If not → return insertion position

            int index = binarySearch(target);
            if (index < list.size() && list.get(index).equals(target))
            {
                return target + " found at index " + index;
            }
            else
            {
                return target + " not found. It can be inserted at index " + index;
            }

        }

        public String toString()
        {
            return list.toString();
        }
    }
