package com.example.smartdigitallibraryapplication.HelperClasses;

public class uploadPDF {
    public String inputTitle,inputAuthor,inputDesc,selectDep,inputPrice,url;

    public uploadPDF(String s, String toString, String string, String s1, String toString1) {
    }

    public uploadPDF(String inputTitle, String inputAuthor, String inputDesc, String selectDep, String inputPrice, String url) {
        this.inputTitle = inputTitle;
        this.inputAuthor = inputAuthor;
        this.inputDesc = inputDesc;
        this.selectDep = selectDep;
        this.inputPrice = inputPrice;
        this.url = url;
    }

    public String getInputTitle() {
        return inputTitle;
    }

    public void setInputTitle(String inputTitle) {
        this.inputTitle = inputTitle;
    }

    public String getInputAuthor() {
        return inputAuthor;
    }

    public void setInputAuthor(String inputAuthor) {
        this.inputAuthor = inputAuthor;
    }

    public String getInputDesc() {
        return inputDesc;
    }

    public void setInputDesc(String inputDesc) {
        this.inputDesc = inputDesc;
    }

    public String getSelectDep() {
        return selectDep;
    }

    public void setSelectDep(String selectDep) {
        this.selectDep = selectDep;
    }

    public String getInputPrice() {
        return inputPrice;
    }

    public void setInputPrice(String inputPrice) {
        this.inputPrice = inputPrice;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
