package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.production.entity.Node;
import com.example.demo.production.model.NodeTreeModel;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.NodeService;
import com.example.demo.production.util.FindsNodeChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/node")
public class NodeController extends BaseController {
    @Autowired
    private NodeService nodeService;
    @Autowired
    private ErpOrderService erpOrderService;


    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree(@RequestParam("erpOrderId") String erpOrderId) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", erpOrderId)
                .orderByAsc("sequence"));
        List<NodeTreeModel> list = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);

        return R.ok().put("list", list);
    }


    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R list(@PathVariable("id") String id) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", id)
                .orderByAsc("sequence"));
        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", nodeList);
    }

    @RequestMapping(value = "/bigNode/{id}", method = RequestMethod.GET)
    public R bigNode(@PathVariable("id") String id) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", id)
                .in("sequence", 1, 2, 3, 4)
                .orderByAsc("sequence")
        );
        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", nodeList);
    }


    @RequestMapping(value = "/tecNode/{id}", method = RequestMethod.GET)
    public R tecNode(@PathVariable("id") String id) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", id)
                .in("sequence", 1, 11, 12, 13)
                .orderByAsc("sequence"));
//        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", ist);
    }

    @RequestMapping(value = "/purchaseNode/{id}", method = RequestMethod.GET)
    public R purchaseNode(@PathVariable("id") String id) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", id)
                .in("sequence", 2, 21, 22, 23)
                .orderByAsc("sequence"));
//        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", ist);
    }

    @RequestMapping(value = "/productionNode/{id}", method = RequestMethod.GET)
    public R productionNode(@PathVariable("id") String id) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", id)
                .in("sequence", 3, 31, 32, 33)
                .orderByAsc("sequence"));
//        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", ist);
    }

    @RequestMapping(value = "/checkNode/{id}", method = RequestMethod.GET)
    public R checkInfo(@PathVariable("id") String id) {
        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", id)
                .in("sequence", 4, 41, 42, 43)
                .orderByAsc("sequence"));
//        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", ist);
    }


    @RequestMapping(value = "/info/{id}", method = RequestMethod.GET)
    public R info(@PathVariable("id") String id) {
        Node node = nodeService.getById(id);
        return R.ok().put("instance", node);
    }

    @RequestMapping(value = "/big/plan", method = RequestMethod.PUT)
    public R bigplan(@RequestBody Node instance) {
        if (nodeService.updateById(instance)) {
            return R.ok("分派成功");
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "/big/withdraw/{id}", method = RequestMethod.POST)
    public R withdraw(@PathVariable("id") String id) {
        Node node = nodeService.getById(id);
        List<Node> nodeList = nodeService.list(
                new QueryWrapper<Node>()
                        .eq("joint_id", node.getJointId())
                        .likeRight("sequence", node.getSequence())
                        .isNotNull("liable_user_id")
                        .ne("sequence", node.getSequence()));
        if (nodeList.size() > 0) {
            return R.error("撤销失败 项目已在执行");
        } else {
            Node node1 = new Node();
            node1.setId(id);
            node1.setNodeName(node.getNodeName());
            node1.setPlanEndTime(null);
            node1.setPlanStartTime(null);
            node1.setLiableUserId("");
            node1.setLiableUserName("");
            if (nodeService.updateById(node1)) {
                return R.ok("撤销成功");
            }
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @RequestMapping(value = "/small/plan", method = RequestMethod.PUT)
    public R smallplan(@RequestBody Node instance) {
        Integer parentSeq = Integer.valueOf(instance.getSequence().toString().substring(0, 1));
        Node node = nodeService.getOne(new QueryWrapper<Node>()
                .eq("sequence", parentSeq)
                .eq("joint_id", instance.getJointId()));
        if (node.getPlanStartTime().getTime() > instance.getPlanStartTime().getTime()) {
            return R.error("计划开始时间不能早于上级时间");
        } else if (node.getPlanEndTime().getTime() < instance.getPlanEndTime().getTime()) {
            return R.error("计划结束时间不能晚于上级时间");
        } else if (nodeService.updateById(instance)) {
            return R.ok("分派成功");
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    @RequestMapping(value = "/small/withdraw/{id}", method = RequestMethod.POST)
    public R smallwithdraw(@PathVariable("id") String id) {
        Node node = nodeService.getById(id);
        if (node.getActualStartTime() != null) {
            return R.error("撤销失败 项目已在执行");
        } else {
            Node node1 = new Node();
            node1.setId(id);
            node1.setNodeName(node.getNodeName());
            node1.setPlanEndTime(null);
            node1.setPlanStartTime(null);
            node1.setLiableUserId("");
            node1.setLiableUserName("");
            if (nodeService.updateById(node1)) {
                return R.ok("撤销成功");
            }
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    @Transactional
    @RequestMapping(value = "/accept/{id}", method = RequestMethod.POST)
    public R accept(@PathVariable("id") String id) {
        Node node = nodeService.getById(id);
        node.setActualStartTime(new Date());

        Integer sequence = node.getSequence();
        String strSequence = String.valueOf(sequence);
        System.out.println(strSequence.substring(1, 2));
        if (strSequence.substring(1, 2).equals("1")) {
            // 如果是 采购 生产的第一道工序
            if (sequence == 21 || sequence == 31) {
                Node bigNode1 = nodeService.getOne(new QueryWrapper<Node>()
                        .eq("joint_id", node.getJointId())
                        .eq("sequence", 1)
                        .isNotNull("actual_end_time"));
                if (bigNode1 != null) {
                    //更新总的开始时间  并且接收
                    Node bigNode = nodeService.getOne(new QueryWrapper<Node>()
                            .eq("joint_id", node.getJointId())
                            .eq("sequence", Integer.parseInt(strSequence.substring(0, 1))));
                    bigNode.setActualStartTime(new Date());
                    nodeService.updateById(bigNode);
                    nodeService.updateById(node);
                    return R.ok("接收成功");
                } else {
                    return R.error("开始失败 工艺尚未完成 不可开始");
                }
            } else if (sequence == 41) {
                Node bigNode1 = nodeService.getOne(new QueryWrapper<Node>()
                        .eq("joint_id", node.getJointId())
                        .eq("sequence", 3)
                        .isNotNull("actual_end_time"));
                if (bigNode1 != null) {
                    //更新总的开始时间  并且接收
                    Node bigNode = nodeService.getOne(new QueryWrapper<Node>()
                            .eq("joint_id", node.getJointId())
                            .eq("sequence", Integer.parseInt(strSequence.substring(0, 1))));
                    bigNode.setActualStartTime(new Date());
                    nodeService.updateById(bigNode);
                    nodeService.updateById(node);
                    return R.ok("接收成功");
                } else {
                    return R.error("开始失败 生产尚未完成 不可开始");
                }
            } else{
                //更新总的开始时间  并且接收
                Node bigNode = nodeService.getOne(new QueryWrapper<Node>()
                        .eq("joint_id", node.getJointId())
                        .eq("sequence", Integer.parseInt(strSequence.substring(0, 1))));
                bigNode.setActualStartTime(new Date());
                nodeService.updateById(bigNode);
                nodeService.updateById(node);
                return R.ok("接收成功");
            }
        } else {
            Integer preSequence = sequence - 1;
            List<Node> preNodeList = nodeService.list(new QueryWrapper<Node>()
                    .eq("joint_id", node.getJointId())
                    .eq("sequence", preSequence));
            boolean okFlag = true;
            for (Node dou : preNodeList) {
                if (dou.getActualEndTime() == null) {
                    okFlag = false;
                }
            }
            if (okFlag) {
                nodeService.updateById(node);
                return R.ok("接收成功");
            } else {
                return R.error("前面节点尚未完成 不可开始");
            }
        }


//        if (nodeService.updateById(node)) {
//            return R.ok("接收成功");
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    @RequestMapping(value = "/finish/{id}", method = RequestMethod.POST)
    public R finish(@PathVariable("id") String id) {
        Node node = nodeService.getById(id);
        node.setActualEndTime(new Date());
        Integer sequence = node.getSequence();
        String strSequence = String.valueOf(sequence);
        List<Node> nodeList = nodeService.list(new QueryWrapper<Node>()
                .eq("joint_id", node.getJointId())
                .isNull("actual_end_time")
                .likeRight("sequence", Integer.parseInt(strSequence.substring(0, 1))));
        if (nodeList.size() == 2) {
            //最后一个任务完成  更新顶层节点 更新本节点结束时间
            Node bigNode = nodeService.getOne(new QueryWrapper<Node>()
                    .eq("joint_id", node.getJointId())
                    .eq("sequence", Integer.parseInt(strSequence.substring(0, 1))));
            bigNode.setActualEndTime(new Date());

            nodeService.updateById(bigNode);
            nodeService.updateById(node);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            nodeService.updateById(node);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
    }


    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Node instance) {
        if (nodeService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Node instance) {
        if (nodeService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String id) {
        List<Node> list = nodeService.list(new QueryWrapper<Node>()
                .eq("parent_id", id)
                .orderByDesc("sequence"));
        if (list.size() > 0) {
            return R.error("存在子节点 不可删除");
        } else {
            nodeService.removeById(id);
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
    }


}