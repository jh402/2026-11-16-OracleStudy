package com.sist.dao;

import java.util.*;
import lombok.Data;

//게시물 한 개에 대한정보
@Data
public class BoardVO {
	private int no, hit;
	private String name, subject, content, pwd;
	private Date regdate;
}
