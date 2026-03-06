package com.example.lab_mis.entity;

import java.util.Objects;

public class Equipment {
    private Long id;
    private String name;
    private String model;
    private String specification;
    private Long labId; // 关联实验室ID
    private Integer status; // 1=可用, 2=维修中, 3=报废
    private String manufacturer;

    // 无参构造
    public Equipment() {}

    // 全参构造
    public Equipment(Long id, String name, String model, String specification,
                     Long labId, Integer status, String manufacturer) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.specification = specification;
        this.labId = labId;
        this.status = status;
        this.manufacturer = manufacturer;
    }

    // Getter 和 Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public Long getLabId() {
        return labId;
    }

    public void setLabId(Long labId) {
        this.labId = labId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    // toString 方法
    @Override
    public String toString() {
        return "Equipment{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", specification='" + specification + '\'' +
                ", labId=" + labId +
                ", status=" + status +
                ", manufacturer='" + manufacturer + '\'' +
                '}';
    }

    // equals 和 hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Equipment)) return false;
        Equipment that = (Equipment) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(name, that.name) &&
                Objects.equals(model, that.model) &&
                Objects.equals(specification, that.specification) &&
                Objects.equals(labId, that.labId) &&
                Objects.equals(status, that.status) &&
                Objects.equals(manufacturer, that.manufacturer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, model, specification, labId, status, manufacturer);
    }
}
