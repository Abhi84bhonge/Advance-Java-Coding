package com.Onetoone;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Voterdetails {

    @Id
    private int vid;
    private String votercardnumber;

    @OneToOne(mappedBy = "voterdet")
    private Person person;

    public Voterdetails() {}

    public Voterdetails(int vid, String votercardnumber) {
        this.vid = vid;
        this.votercardnumber = votercardnumber;
    }

    public int getVid() {
        return vid;
    }

    public void setVid(int vid) {
        this.vid = vid;
    }

    public String getVotercardnumber() {
        return votercardnumber;
    }

    public void setVotercardnumber(String votercardnumber) {
        this.votercardnumber = votercardnumber;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    @Override
    public String toString() {
        return "Voterdetails [vid=" + vid + ", votercardnumber=" + votercardnumber + "]";
    }
}
