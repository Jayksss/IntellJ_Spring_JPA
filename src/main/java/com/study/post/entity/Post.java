package com.study.post.entity;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import javax.persistence.*;

@Entity
@Data
public class Post {

    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "PS_ID")
    private Integer psId;

    @Column(name = "BBS_ID")
    private Integer bbsId;

    @Column(name = "PS_TTL")
    private String psTtl;

    @Column(name = "PS_CNTN")
    private String psCntn;

    @Column(name = "PS_ATTC_FL_NM")
    private String psAttcFlNm;

    @Column(name = "PS_ATTC_FL_PT")
    private String psAttcFlPt;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
    }
}
