package com.office.ex;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDao extends DatabaseConnection {

	public int insertMewMember(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "insert into tbl_member(memId, memPw, memMail) values(?, ?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	public MemberDto selectMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<MemberDto> memberDtos = new ArrayList<MemberDto>();
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "select * from tbl_member " + "where memId = ? and memPw = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				
				MemberDto dto = new MemberDto();
				
				int memNo = rs.getInt("memNo");
				String memId = rs.getString("memId");
				String memPw = rs.getString("memPw");
				String memMail = rs.getString("memMail");
				
				dto.setMemNo(memNo);
				dto.setMemId(memId);
				dto.setMemPw(memPw);
				dto.setMemMail(memMail);
				
				memberDtos.add(dto);
				
			}
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return memberDtos.size() > 0 ? memberDtos.get(0) : null;
		
	}
	
	public int updateByMemId(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "update tbl_member " + "set memPw = ?, memMail = ? " + "where memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemPw());
			pstmt.setString(2, memberDto.getMemMail());
			pstmt.setString(3, memberDto.getMemId());
			
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
	}

	public int deleteMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "delete from tbl_member " + "where memId = ? and memPw = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
	}
	
}
