import java.io.*;
import java.util.*;

public class IndividualAssignment {
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) throws IOException{
        System.out.println( "**Welcome to Social Network Management System**");
        //Print the muen
        printMuen();

        //Ask for input and get a validated menu choice (1-8)
        int actionInt = askForInput();

        String filePath = "";
        Boolean fileExsit = false;
        // declare object 
        Adjacency adjacencyInput = null;
        
        //Fuction to process the menu choice
        while (actionInt != 8){
            switch (actionInt) {
                case 1:
                    if (fileExsit && adjacencyInput != null) {
                        adjacencyInput.action1Print();
                    } else {
                        System.out.println("\n--Please load a graph first--");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
                case 2:
                    if (fileExsit && adjacencyInput != null) {
                        adjacencyInput.action2AddVertex();
                    } else {
                        System.out.println("\n--Please load a graph first--");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
                case 3:
                    if (fileExsit && adjacencyInput != null) {
                        adjacencyInput.action3RemoveVertex();
                    } else {
                        System.out.println("\n--Please load a graph first--");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
                case 4:
                    if (fileExsit && adjacencyInput != null) {
                        adjacencyInput.action4AddEdge();
                    } else {
                        System.out.println("\n--Please load a graph first--");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
                case 5:
                    if (fileExsit && adjacencyInput != null) {
                        adjacencyInput.action5RemoveEdge();
                    } else {
                        System.out.println("\n--Please load a graph first--");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
                case 6:
                    if (fileExsit && adjacencyInput != null) {
                        adjacencyInput.action6SaveToFile();
                    } else {
                        System.out.println("\n--Please load a graph first--");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
                case 7:
                    System.out.print("Please enter the file name: ");
                    String fileName = input.nextLine();
                    File file = new File(fileName);
                    if (file.exists() && file.isFile()){
                        filePath = fileName;
                        fileExsit = true;
                        //invoke the convertLinesTo2DList function, return a 2D ArrayList
                        ArrayList<ArrayList<String>> List2D = convertLinesTo2DList(filePath);
                        //create an Adjacency object and store it for use by other menu cases
                        adjacencyInput = new Adjacency(List2D,filePath);
                        //print the number of vertex and edges
                        System.out.print("#of vertex: " + adjacencyInput.getNumberOfVertex() + ", ");
                        System.out.println("#of edges: " + adjacencyInput.getNumberOfEdges());
                    }
                    else {
                        //error message
                        System.out.println("Error on loading the graph from the file (" + fileName + ").");
                    }
                    //print the muen and ask for input again
                    printMuen();
                    actionInt = askForInput();
                    break;
            }
        }
        if (actionInt == 8){
            System.out.println("Thank you for using the system.");
        }
        input.close();
    }


//Function to ask for input and validate it
    public static int askForInput(){
        String actionString;
        int actionInt = 0;
        boolean inputInvalid = true;

        System.out.print("Please select an action: ");
        actionString = input.nextLine();

        while (inputInvalid) {
            //Check if the input is an integer
            if (actionString.matches("\\d+")) {
                actionInt = Integer.parseInt(actionString);
                //Check if the integer is between 1 and 8
                if (actionInt >= 1 && actionInt <= 8) {
                    inputInvalid = false;
                } else {
                    System.out.println("The menu option must be between 1 and 8");
                    System.out.print("Please select an action: ");
                    actionString = input.nextLine();
                }
            } else {
                System.out.println("The menu option must be an integer");
                System.out.print("Please select an action: ");
                actionString = input.nextLine();
            }
        }
        return actionInt;
    }

//Function to print the muen
    public static void printMuen() {
        System.out.println("");
        System.out.println("Action Meun");
        System.out.println("1.Print the adjacency list of the current graph in ascending order by row.");
        System.out.println("2.Add a vertex to the current graph");
        System.out.println("3.Remove a vertex from the current graph.");
        System.out.println("4.Add an edge to the current graph.");
        System.out.println("5.Remove an edge from the current graph.");
        System.out.println("6.Save the adjacency list of the current graph to a file.");
        System.out.println("7.Load the graph from a file.");
        System.out.println("8.Exit");
        System.out.println("");
    }

//Function to convert lines from a file into a 2D ArrayList
    public static ArrayList<ArrayList<String>> convertLinesTo2DList(String filePath) throws IOException {
        ArrayList<ArrayList<String>> result = new ArrayList<>();
        ArrayList<String> row = new ArrayList<>();

        File file = new File(filePath);
        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            //Get the line in array form
            String[] part = line.split("[:,]");  
            //Place the array into a ArrayList row
            for (int i = 0; i < part.length; i++) {
                row.add(part[i]); 
            }
            //Place the row into result and clear row for next use
            result.add(new ArrayList<>(row));
            row.clear();
        }
        reader.close();
        return result;
    }
}

class Adjacency{
    private int NumberOfVertex; //Also number of rows
    private ArrayList<String> Vertex = new ArrayList<String>(); //ArrayList.get(i).get(0)
    private int NumberOfEdges; //Number of neighbors divided by 2
    private ArrayList<ArrayList<String>> adjacencyList; //The whole adjacency list, inculde vertex and neighbors
    private String FileAdress; //File path of the loaded file

    //constructor
    public Adjacency(ArrayList<ArrayList<String>> Array2D,String filePath) {
    //Initialize NumberOfVertex
        NumberOfVertex = Array2D.size();
    //Initialize Vertex list
        for (int i = 0; i < Array2D.size(); i++) {
            Vertex.add(Array2D.get(i).get(0));
        }
    //Initialize NumberOfEdges
        int edgesCount = 0;
        for (int i = 0; i < Array2D.size(); i++) {
            for (int j = 1; j < Array2D.get(i).size(); j++) {
                edgesCount++;
            }
        }
        NumberOfEdges = edgesCount / 2;
    // Initialize adjacencyList
        adjacencyList = Array2D;
    // Initialize filePath
        FileAdress = filePath;
    }

    public int getNumberOfVertex() {
        return NumberOfVertex;
    }   
    public int getNumberOfEdges() {
        return NumberOfEdges;
    }

    //Print the adjacency list of the current graph in ascending order by row
    public void action1Print(){
        //Create a copy
        ArrayList<ArrayList<String>> sorted = new ArrayList<>();
        for (ArrayList<String> row : adjacencyList) {
            sorted.add(new ArrayList<>(row));  // Copies the inner list
        }
        // Create Comparator to sort by vertex
        Comparator<ArrayList<String>> vertexComparator = new Comparator<ArrayList<String>>() {
            @Override
            public int compare(ArrayList<String> row1, ArrayList<String> row2) {
                return row1.get(0).compareTo(row2.get(0));
            }
        };
        // Sort the copy
        sorted.sort(vertexComparator);

    //Print the adjacency list from the sorted copy
        for (int i = 0; i < sorted.size(); i++){
            //Get each row
            ArrayList<String> row = sorted.get(i);
            //Print in row (With formatting)
            for (int j = 0; j < row.size(); j++){
                //Write the vertex and the ":"
                if (j == 0){
                    System.out.print(row.get(j) + ":");
                }
                //Print the last neighbor without ","
                else if (j == row.size() - 1){
                    System.out.print(row.get(j));
                }
                //Print other neighbors with ","
                else {
                    System.out.print(row.get(j) + ",");
                }
            }
            //New line after each row
        System.out.print("\n");
        }
    }

    //Add a vertex to the current graph (not write to file yet)
    public void action2AddVertex(){
        System.out.print("Please enter a vertex name:");
        String newVertex = IndividualAssignment.input.nextLine();
        boolean NotExists = true;
        //Check if the vertex already exists
        for (int i = 0; i < Vertex.size(); i++) {
            if (newVertex.equals(Vertex.get(i))) {
                System.out.println("Vertex already exists.");
                NotExists = false;
                break;
            }
        }
        if (NotExists){
            // add to Vertex list
            Vertex.add(newVertex);
            //Write the new vertex to the adjacencyList
            ArrayList<String> newRow = new ArrayList<>();
            newRow.add(newVertex);
            adjacencyList.add(newRow);
            //Update NumberOfVertex
            NumberOfVertex = Vertex.size();
        }
    }

    //Remove a vertex from the current graph (not write to file yet)
    public void action3RemoveVertex(){
        System.out.print("Please enter a vertex name:");
        String removeVertex = IndividualAssignment.input.nextLine();
        boolean Exists = false;
        int removeIndex = 0;

         //Check if the vertex already exists
        for (int i = 0; i < Vertex.size(); i++) {
            if (removeVertex.equals(Vertex.get(i))) {
                Exists = true;
                removeIndex = i;
                break;
            }
        }
        //If exists, remove it
        if (Exists){
            //Remove from Vertex list
            Vertex.remove(removeIndex);
            //Remove from adjacencyList
            adjacencyList.remove(removeIndex);
            //Remove from other vertex's neighbor list
            for (int i = 0; i < adjacencyList.size(); i++) {
                //Remove in row
                ArrayList<String> row = adjacencyList.get(i);
                row.remove(removeVertex);
                //Set the updated row back to adjacencyList
                adjacencyList.set(i, row);
            }
            //Update NumberOfVertex
            NumberOfVertex = Vertex.size();
        }
        else {
            System.out.println("No such vertex exists for deletion.");
        }
    }

    //Add an edge to the current graph (not write to file yet)
    public void action4AddEdge(){
        //Ask for the two endpoints
        System.out.print("Please enter the first endpoint of the edge:");
        String endpoint1 = IndividualAssignment.input.nextLine();
        System.out.print("Please enter the second endpoint of the edge:");
        String endpoint2 = IndividualAssignment.input.nextLine();

        boolean Exists = false;
        boolean ExistsEndpoint1 = false;
        boolean ExistsEndpoint2 = false;
        boolean NotExists = false;
        String newVertexToAdd1 = endpoint1;
        String newVertexToAdd2 = endpoint2;

        //Check if both vertex exist
        for (int i = 0; i < Vertex.size(); i++) {
            //Find the Vertex matching endpoint1
            if (endpoint1.equals(Vertex.get(i))) {
                //Check if endpoint2 is in endpoint1's neighbor list
                for (int j = 1; j < adjacencyList.get(i).size(); j++) {
                    if (endpoint2.equals(adjacencyList.get(i).get(j))) {
                        Exists = true;
                        break;
                    }
                }
            }
        }
        //Check if endpoint1 or endpoint2 does not exist in the Vertex list
        for (int i = 0; i < Vertex.size(); i++) {
            if (endpoint1.equals(Vertex.get(i))) {
                ExistsEndpoint1 = true;
                break;
            }
        }
        for (int i = 0; i < Vertex.size(); i++) {
            if (endpoint2.equals(Vertex.get(i))) {
                ExistsEndpoint2 = true;
                break;
            }
        }
        if (! ExistsEndpoint1 || ! ExistsEndpoint2) {
            NotExists = true;
        }
        //If endpoint does not exist, add it to the Vertex list and adjacencyList
        if (NotExists) {
            if (!ExistsEndpoint1) {
                Vertex.add(newVertexToAdd1);
                ArrayList<String> newRow = new ArrayList<>();
                newRow.add(newVertexToAdd1);
                adjacencyList.add(newRow);
            }
            if (!ExistsEndpoint2) {
                Vertex.add(newVertexToAdd2);
                ArrayList<String> newRow = new ArrayList<>();
                newRow.add(newVertexToAdd2);
                adjacencyList.add(newRow);
            }
            NumberOfVertex = Vertex.size();
        }
        //If the edge (2 Point exsit) already exists, print message
        if (Exists) {
            System.out.println("Edge already exists.");
        }
        //Endpoints does not exist also run this part to add the neighbor list
        else {
            //Add endpoint2 to endpoint1's neighbor list
            for (int i = 0; i < Vertex.size(); i++) {
                if (endpoint1.equals(Vertex.get(i))) {
                    adjacencyList.get(i).add(endpoint2);
                    break;
                }
            }
            //Add endpoint1 to endpoint2's neighbor list
            for (int i = 0; i < Vertex.size(); i++) {
                if (endpoint2.equals(Vertex.get(i))) {
                    adjacencyList.get(i).add(endpoint1);
                    break;
                }
            }
            //Update NumberOfEdges
            NumberOfEdges += 1;
        }
    }

    //Remove an edge from the current graph (not write to file yet)
    public void action5RemoveEdge(){
        //Ask for the two endpoints
        System.out.print("Please enter the first endpoint of the edge:");
        String endpoint1 = IndividualAssignment.input.nextLine();
        System.out.print("Please enter the second endpoint of the edge:");
        String endpoint2 = IndividualAssignment.input.nextLine();
        
        boolean Exists = false;

        //Check if both vertex exist
        for (int i = 0; i < Vertex.size(); i++) {
            //Find the Vertex matching endpoint1
            if (endpoint1.equals(Vertex.get(i))) {
                //Check if endpoint2 is in endpoint1's neighbor list
                for (int j = 1; j < adjacencyList.get(i).size(); j++) {
                    if (endpoint2.equals(adjacencyList.get(i).get(j))) {
                        Exists = true;
                        break;
                    }
                }
            }
        }

        if (Exists) {
            //Remove endpoint1 from endpoint2's neighbor list
            for (int i = 0; i < Vertex.size(); i++) {
                if (endpoint2.equals(Vertex.get(i))) {
                    adjacencyList.get(i).remove(endpoint1);
                    break;
                }
            }
            //Remove endpoint2 from endpoint2's neighbor list
            for (int i = 0; i < Vertex.size(); i++) {
                if (endpoint1.equals(Vertex.get(i))) {
                    adjacencyList.get(i).remove(endpoint2);
                    break;
                }
            }
        //Update NumberOfEdges
            NumberOfEdges -= 1;
        }
        else {
            System.out.println("No such edge exists for deletion.");
        }

    }        

    //Save the adjacency list of the current graph to a file
    public void action6SaveToFile() throws IOException {
        System.out.print("Enter a file name:");
        String saveFileName = IndividualAssignment.input.nextLine();
        File saveFile = new File(saveFileName);
        //Create a copy
        ArrayList<ArrayList<String>> sorted = new ArrayList<>();
        for (ArrayList<String> row : adjacencyList) {
            sorted.add(new ArrayList<>(row));  // Copies the inner list
        }
        // Create Comparator to sort by vertex
        Comparator<ArrayList<String>> vertexComparator = new Comparator<ArrayList<String>>() {
            @Override
            public int compare(ArrayList<String> row1, ArrayList<String> row2) {
                return row1.get(0).compareTo(row2.get(0));
            }
        };
        // Sort the copy
        sorted.sort(vertexComparator);
        try{
                FileWriter writer = new FileWriter(saveFile,false); 
                for (int i = 0; i < sorted.size(); i++){
                    //Get each row
                    ArrayList<String> row = sorted.get(i);
                    //Print in row
                    for (int j = 0; j < row.size(); j++){
                        //Write the vertex and the ":"
                        if (j == 0){
                            writer.write(row.get(j) + ":");
                        }
                        //Write the last neighbor without ","
                        else if (j == row.size() - 1){
                            writer.write(row.get(j));
                        }
                        //Write other neighbors with ","
                        else {
                            writer.write(row.get(j) + ",");
                        }
                    }
                    //New line after each row
                    writer.write("\n");
                }
                writer.close();
            } 
            catch (FileNotFoundException e){
                System.out.println("Error on writing to the file " + saveFileName + ".");
            }
    }
}
