package com.vvts.entity;
import javax.persistence.*;

/**
 * @auther: Hari Poudel
 * 
 */
@Entity
@Table(name = "role_module")
public class RoleModule {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "module_name",nullable = false)
    private String moduleName;

    @Column(name = "is_active",nullable = false)
    private Boolean isActive = true;

}
