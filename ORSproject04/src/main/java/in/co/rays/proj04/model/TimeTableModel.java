package in.co.rays.proj04.model;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.bean.TimeTableBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;

public class TimeTableModel extends BaseModel<TimeTableBean> {

	@Override
	public long add(TimeTableBean bean) throws ApplicationException, DuplicateRecordException {
		
		return 0;
	}

	@Override
	public void update(TimeTableBean bean) throws ApplicationException, DuplicateRecordException {
		
		
	}

	@Override
	public String getTable() {
		
		return null;
	}

	@Override
	public TimeTableBean getBean() {
		
		return null;
	}

	@Override
	public String getWhereClause(TimeTableBean bean) {
		
		return null;
	}

}