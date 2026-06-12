package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import javax.persistence.Id;

@TableName("SYS_JOB_CALENDAR")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SysJobCalendarDO {
        @Id
        @TableId(type = IdType.UUID)
        private String id;

        private Integer state;

        private String organizationId;

        @lombok.Getter
        private static String year;

        private String month;

        private String day;

        public void setId(String id) {
                this.id = id;
        }

        public void setState(Integer state) {
                this.state = state;
        }

        public void setOrganizationId(String organizationId) {
                this.organizationId = organizationId;
        }

        public void setYear(String year) {
                this.year = year;
        }

        public void setMonth(String month) {
                this.month = month;
        }

        public void setDay(String day) {
                this.day = day;
        }

        public boolean equals(Object o) {
                if (o == this)
                        return true;
                if (!(o instanceof SysJobCalendarDO))
                        return false;
                SysJobCalendarDO other = (SysJobCalendarDO)o;
                if (!other.canEqual(this))
                        return false;
                Object this$id = getId(), other$id = other.getId();
                if ((this$id == null) ? (other$id != null) : !this$id.equals(other$id))
                        return false;
                Object this$state = getState(), other$state = other.getState();
                if ((this$state == null) ? (other$state != null) : !this$state.equals(other$state))
                        return false;
                Object this$organizationId = getOrganizationId(), other$organizationId = other.getOrganizationId();
                if ((this$organizationId == null) ? (other$organizationId != null) : !this$organizationId.equals(other$organizationId))
                        return false;
                Object this$year = getYear(), other$year = other.getYear();
                if ((this$year == null) ? (other$year != null) : !this$year.equals(other$year))
                        return false;
                Object this$month = getMonth(), other$month = other.getMonth();
                if ((this$month == null) ? (other$month != null) : !this$month.equals(other$month))
                        return false;
                Object this$day = getDay(), other$day = other.getDay();
                return !((this$day == null) ? (other$day != null) : !this$day.equals(other$day));
        }

        protected boolean canEqual(Object other) {
                return other instanceof SysJobCalendarDO;
        }

        public int hashCode() {
                int PRIME = 59;
                int result = 1;
                Object $id = getId();
                result = result * 59 + (($id == null) ? 43 : $id.hashCode());
                Object $state = getState();
                result = result * 59 + (($state == null) ? 43 : $state.hashCode());
                Object $organizationId = getOrganizationId();
                result = result * 59 + (($organizationId == null) ? 43 : $organizationId.hashCode());
                Object $year = getYear();
                result = result * 59 + (($year == null) ? 43 : $year.hashCode());
                Object $month = getMonth();
                result = result * 59 + (($month == null) ? 43 : $month.hashCode());
                Object $day = getDay();
                return result * 59 + (($day == null) ? 43 : $day.hashCode());
        }

        public String toString() {
                return "SysJobCalendarDO(id=" + getId() + ", state=" + getState() + ", organizationId=" + getOrganizationId() + ", year=" + getYear() + ", month=" + getMonth() + ", day=" + getDay() + ")";
        }

        public String getId() {
                return this.id;
        }

        public Integer getState() {
                return this.state;
        }

        public String getOrganizationId() {
                return this.organizationId;
        }

        public String getMonth() {
                return this.month;
        }

        public String getDay() {
                return this.day;
        }

}

//import com.baomidou.mybatisplus.annotation.IdType;
//import com.baomidou.mybatisplus.annotation.TableId;
//import com.baomidou.mybatisplus.annotation.TableName;
//import lombok.Data;
//import org.springframework.data.annotation.Id;
//
//import java.util.Date;


//@Data
//@TableName("ST_OUTSTORAGE")
//public class SysJobCalendarDO {
//        /**
//         * 主键
//         */
//        @Id
//        @TableId(type = IdType.UUID)
//        private String id;
//        /**
//         * 出库单编号
//         */
//        private String outStorageNo;
//        /**
//         * 接收人ID
//         */
//        private String receiverId;
//        /**
//         * 接收人
//         */
//        private String receiverName;
//        /**
//         * 接收时间
//         */
//        private Date receiveTime;
//        /**
//         * 接收部门ID
//         */
//        private String receiveDepId;
//        /**
//         * 接收部门
//         */
//        private String receiveDepName;
//        /**
//         * 创建人ID
//         */
//        private String createUserId;
//        /**
//         * 创建人
//         */
//        private String createUserName;
//        /**
//         * 创建时间
//         */
//        private Date createTime;
//        /**
//         * 更新人ID
//         */
//        private String updateUserId;
//        /**
//         * 更新人
//         */
//        private String updateUserName;
//        /**
//         * 更新时间
//         */
//        private Date updateTime;
//        /**
//         * 出库类别
//         */
//        private String outStorageCategory;
//        /**
//         * 确定标识
//         */
//        private Integer ensureFlag;
//        /**
//         * 备注
//         */
//        private String remarks;
//
//        private String orderNo;
//}

