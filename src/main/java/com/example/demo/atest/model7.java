package com.example.demo.atest;

import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.pojo.domain.FileInfoDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IAceCode;
import com.csicit.ace.interfaces.service.IFile;
import com.csicit.ace.interfaces.service.IMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

@RestController
@RequestMapping(value = "model7")
public class model7 {

    @Autowired
    private IFile iFile;

    /**
     * 加载指定表单关联的附件列表
     *
     * @return 返回附件列表
     */

    @RequestMapping(method = RequestMethod.GET)
    public R testA() {
        List<FileInfoDO> list = iFile.listFileByFormId("testEnclosure1", "111");
        return R.ok().put("list", list);
    }


    @RequestMapping(value = "download",method = RequestMethod.GET)
    public void download(@RequestParam Map<String,Object> params, HttpServletResponse response) throws IOException {
//        List<FileInfoDO> list = iFile.listFileByFormId("testEnclosure1", "111");
        InputStream stream = iFile.download(params.get("configurationKey").toString(), params.get("fileToken").toString());
//        return stream;
    }



    //    @AceAuth("删除学生对象")
    @RequestMapping(value = "deleteFileByFileId",method = RequestMethod.DELETE)
    public R deleteFileByFileId(@RequestBody Map<String,Object> params) {
        try {
            iFile.deleteFileByFileId(params.get("configurationKey").toString(),params.get("fileId").toString());
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        } catch (Exception e) {
            return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
        }
    }
}