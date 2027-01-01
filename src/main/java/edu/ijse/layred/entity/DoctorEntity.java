package edu.ijse.layred.entity;

public class DoctorEntity {

        private int doctorId;
        private String name;
        private String specialization;
        private int contactNumber;

        public DoctorEntity(int doctorId, String name, String specialization, int contactNumber) {
            this.doctorId = doctorId;
            this.name = name;
            this.specialization = specialization;
            this.contactNumber = contactNumber;
        }

        public int getDoctorId() {
            return doctorId;
        }

        public String getName() {
            return name;
        }

        public String getSpecialization() {
            return specialization;
        }

        public int getContactNumber() {
            return contactNumber;
        }

        public void setDoctorId(int doctorId) {
            this.doctorId = doctorId;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setSpecialization(String specialization) {
            this.specialization = specialization;
        }

        public void setContactNumber(int contactNumber) {
            this.contactNumber = contactNumber;
        }

        @Override
        public String toString() {
            return "DoctorDTO{" +
                    "doctorId=" + doctorId +
                    ", name='" + name + '\'' +
                    ", specialization='" + specialization + '\'' +
                    ", contactNumber=" + contactNumber +
                    '}';
        }

}
