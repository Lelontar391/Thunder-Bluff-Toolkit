package com.thunder.bluff.ret;

import java.io.Serializable;

/**
 * <b><code>IResultCode</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/11/11 4:22 PM.
 *
 * @author zhennan.Xu
 * @since Thunder-Bluff-Toolkit
 */
public interface IResultCode extends Serializable {

    /**
     * 获取消息
     *
     * @return
     */
    String getMessage();

    /**
     * 获取状态码
     *
     * @return
     */
    int getCode();

}
