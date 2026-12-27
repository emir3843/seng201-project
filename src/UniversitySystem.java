// 3 yapiyi (liste, kuyruk, yigin) bir arada kullanan ana sinif. Main sadece bunu kullaniyor
public class UniversitySystem {
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;

    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    // asagidaki 3 metot sadece ilgili yapiya ekleme yapiyor
    public void addStudent(Student student) {
        studentList.addStudent(student);
    }

    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    // kuyruktan siradaki istegi alir (ilk gelen ilk cikar)
    // ogrenciyi listede arayip ismini yazdiriyorum, id yerine isim gorunsun diye
    public RegistrationRequest processRegistrationRequest() {
        RegistrationRequest request = registrationQueue.dequeue();
        if (request == null) {
            System.out.println("  No registration requests waiting in the queue.");
            return null;
        }

        Student student = studentList.findStudent(request.getStudentId());
        if (student != null) {
            System.out.println("  Processed: " + student.getName()
                    + " (ID: " + student.getStudentId() + ") registered for "
                    + request.getCourseCode() + " [requestTime=" + request.getRequestTime() + "]");
        } else {
            System.out.println("  Processed with warning: student ID " + request.getStudentId()
                    + " not found for course " + request.getCourseCode());
        }
        return request;
    }

    // ekstra ozellik: son birakilan dersi yigindan alip tekrar kayit kuyruguna ekliyor
    // yanlislikla ders birakan ogrenci icin geri alma gibi dusundum
    public boolean undoLastDrop(long requestTime) {
        DropRecord lastDrop = dropStack.pop();
        if (lastDrop == null) {
            System.out.println("  No drop record available to undo.");
            return false;
        }
        RegistrationRequest restored = new RegistrationRequest(
                lastDrop.getStudentId(),
                lastDrop.getCourseCode(),
                requestTime
        );
        registrationQueue.enqueue(restored);
        System.out.println("  Undid drop and re-queued: " + restored);
        return true;
    }

    // listeyi, kuyrugu ve yigini sirayla yazdirir
    public void printSystemState() {
        System.out.println("-- Registered Students (Linked List, count=" + studentList.getSize() + ") --");
        studentList.printList();
        System.out.println("-- Pending Registration Queue (FIFO, count=" + registrationQueue.size() + ") --");
        registrationQueue.printQueue();
        System.out.println("-- Course Drop History (LIFO Stack, count=" + dropStack.size() + ") --");
        dropStack.printStack();
    }

    // ogrencileri gpa'ya gore buyukten kucuge siralar
    // listeyi bozmamak icin once diziye kopyaliyorum, siralamayi kopya uzerinde yapiyorum
    public void sortAndPrintStudentsByGpa() {
        Student[] students = studentList.toArray();
        if (students.length == 0) {
            System.out.println("  (No students to sort)");
            return;
        }
        mergeSort(students, 0, students.length - 1);
        System.out.println("-- Students Sorted by GPA (Descending, Merge Sort) --");
        for (int i = 0; i < students.length; i++) {
            System.out.println("  " + (i + 1) + ". " + students[i]);
        }
    }

    // diziyi ikiye bolup her yariyi ayri siraliyor, sonra merge ile birlestiriyor
    private void mergeSort(Student[] arr, int left, int right) {
        // tek eleman kaldiysa zaten sirali, duruyoruz
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // sirali iki yariyi tek sirali parca haline getiriyor
    private void merge(Student[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        // iki yariyi gecici dizilere kopyaliyorum
        Student[] leftArr = new Student[leftSize];
        Student[] rightArr = new Student[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // gpa'si buyuk olan one geciyor. >= kullandim ki esit gpa'larda sira bozulmasin (stable)
        while (i < leftSize && j < rightSize) {
            if (leftArr[i].getGpa() >= rightArr[j].getGpa()) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // bir tarafta eleman kaldiysa onlari da sona ekliyorum
        while (i < leftSize) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }
}
