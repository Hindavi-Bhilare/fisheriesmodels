package com.asvini.fisheriesmodels.models;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
@FilterDef(name = "ClientIdCheck", parameters = @ParamDef(name = "clientIdParam", type = String.class))
@Filter(name = "ClientIdCheck", condition = "clientId = :clientIdParam")
public abstract class BaseEntity {
}
