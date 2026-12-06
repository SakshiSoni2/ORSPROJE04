package in.co.rays.proj04.model;

import in.co.rays.proj04.bean.FacultyBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;

public class FacultyModel extends BaseModel<FacultyBean>{

	@Override
	public long add(FacultyBean bean) throws ApplicationException, DuplicateRecordException {
		
		return 0;
	}

	@Override
	public void update(FacultyBean bean) throws ApplicationException, DuplicateRecordException {
		
		
	}

	@Override
	public String getTable() {
		
		return null;
	}

	@Override
	public FacultyBean getBean() {
		
		return null;
	}

	@Override
	public String getWhereClause(FacultyBean bean) {
		
		return null;
	}

}
