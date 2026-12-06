package in.co.rays.proj04.model;

import in.co.rays.proj04.bean.CourseBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;

public class CourseModel extends BaseModel<CourseBean> {

	@Override
	public long add(CourseBean bean) throws ApplicationException, DuplicateRecordException {
		
		return 0;
	}

	@Override
	public void update(CourseBean bean) throws ApplicationException, DuplicateRecordException {
		
		
	}

	@Override
	public String getTable() {
		
		return null;
	}

	@Override
	public CourseBean getBean() {
		
		return null;
	}

	@Override
	public String getWhereClause(CourseBean bean) {
		
		return null;
	}

}
