

package org.feiyy.service;


import com.baomidou.mybatisplus.extension.service.IService;
import org.feiyy.common.utils.PageUtils;
import org.feiyy.common.entity.SysLogEntity;

import java.util.Map;


/**
 * 系统日志
 *
 *
 */
public interface SysLogService extends IService<SysLogEntity> {

    PageUtils queryPage(Map<String, Object> params);

}
