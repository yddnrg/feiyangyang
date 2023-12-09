

package org.feiyy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.feiyy.common.utils.PageUtils;
import org.feiyy.common.entity.SysRoleEntity;

import java.util.List;
import java.util.Map;


/**
 * 角色
 *
 *
 */
public interface SysRoleService extends IService<SysRoleEntity> {

	PageUtils queryPage(Map<String, Object> params);

	void saveRole(SysRoleEntity role);

	void update(SysRoleEntity role);

	void deleteBatch(Long[] roleIds);

	
	/**
	 * 查询用户创建的角色ID列表
	 */
	List<Long> queryRoleIdList(Long createUserId);
}
