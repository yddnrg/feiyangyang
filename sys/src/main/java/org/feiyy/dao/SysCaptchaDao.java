

package org.feiyy.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.feiyy.common.entity.SysCaptchaEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 验证码
 *
 *
 */
@Mapper
public interface SysCaptchaDao extends BaseMapper<SysCaptchaEntity> {

}
