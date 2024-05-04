package com.study.post.entity;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class Board {

    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "BBS_ID")
    private Integer bbsId;

    @Column(name = "BBS_TTL")
    private String bbsTtl;
}
