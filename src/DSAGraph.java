public class DSAGraph {
    private DSALinkedList vertices;

    public DSAGraph() {
        vertices = new DSALinkedList();
    }

    public boolean addVertex(String code, String name) {
        if (findVertex(code) != null) {
            return false;
        }

        DSAGraphVertex newVertex = new DSAGraphVertex(code, name);
        vertices.insertLast(newVertex);
        return true;
    }

    public void addEdge(String code1, String code2, double distance) {
        DSAGraphVertex vertex1 = findVertex(code1);
        DSAGraphVertex vertex2 = findVertex(code2);

        if (vertex1 != null && vertex2 != null) {
            vertex1.addEdge(vertex2, distance);
        }
    }

    public DSAGraphVertex findVertex(String code) {
        DSALinkedList.DSAListNode current = vertices.head;
        while (current != null) {
            DSAGraphVertex vertex = (DSAGraphVertex) current.getValue();
            if (vertex.getCode().equals(code)) {
                return vertex;
            }
            current = current.getNext();
        }
        return null;
    }

public void removeVertex(String code) {
    DSALinkedList.DSAListNode current = vertices.head;
    DSALinkedList.DSAListNode prev = null;

    while (current != null) {
        DSAGraphVertex vertex = (DSAGraphVertex) current.getValue();
        if (vertex.getCode().equals(code)) {
            // Remove all edges associated with the vertex
            removeEdgesWithVertex(vertex);

            // Remove the vertex from the list of vertices
            if (prev == null) {
                vertices.head = current.getNext();
            } else {
                prev.setNext(current.getNext());
            }
            break; 
        }
        prev = current;
        current = current.getNext();
    }
}

private void removeEdgesWithVertex(DSAGraphVertex vertex) {
    DSAGraphEdge edge = vertex.getFirstEdge();
    while (edge != null) {
        DSAGraphEdge nextEdge = edge.getNextEdge();
        removeEdge(vertex, edge.getVertex());
        edge = nextEdge;
    }

    // Remove incoming edges
    DSALinkedList.DSAListNode current = vertices.head;
    while (current != null) {
        DSAGraphVertex v = (DSAGraphVertex) current.getValue();
        removeEdge(v, vertex);
        current = current.getNext();
    }
}

private void removeEdge(DSAGraphVertex vertex1, DSAGraphVertex vertex2) {
    DSAGraphEdge prevEdge = null;
    DSAGraphEdge currentEdge = vertex1.getFirstEdge();
    while (currentEdge != null) {
        if (currentEdge.getVertex() == vertex2) {
            if (prevEdge != null) {
                prevEdge.setNextEdge(currentEdge.getNextEdge());
            } else {
                vertex1.edges = currentEdge.getNextEdge();
            }
            break;
        }
        prevEdge = currentEdge;
        currentEdge = currentEdge.getNextEdge();
    }
}

    
    
    public class DSAGraphVertex {
        private String code;
        private String name;
        private DSAGraphEdge edges;

        public DSAGraphVertex(String code, String name) {
            this.code = code;
            this.name = name;
            this.edges = null;
        }

        public String getCode() {
            return code;
        }

        public void addEdge(DSAGraphVertex vertex, double distance) {
            DSAGraphEdge newEdge = new DSAGraphEdge(vertex, distance);
            newEdge.setNextEdge(edges);
            edges = newEdge;
        }

        public DSAGraphEdge getFirstEdge() {
            return edges;
        }
    }

    public class DSAGraphEdge {
        private DSAGraphVertex vertex;
        private DSAGraphEdge nextEdge;
        private double distance;

        public DSAGraphEdge(DSAGraphVertex vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
            this.nextEdge = null;
        }

        public DSAGraphVertex getVertex() {
            return vertex;
        }

        public DSAGraphEdge getNextEdge() {
            return nextEdge;
        }

        public void setNextEdge(DSAGraphEdge nextEdge) {
            this.nextEdge = nextEdge;
        }

        public double getDistance() {
            return distance;
        }
    }
}
