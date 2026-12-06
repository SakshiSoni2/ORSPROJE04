package in.co.rays.proj04.model;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;

public class SubjectModel extends BaseModel<SubjectBean>{

	@Override
	public long add(SubjectBean bean) throws ApplicationException, DuplicateRecordException {
		
		return 0;
	}

	@Override
	public void update(SubjectBean bean) throws ApplicationException, DuplicateRecordException {
		
		
	}

	@Override
	public String getTable() {
		
		return null;
	}

	@Override
	public SubjectBean getBean() {
		
		return null;
	}

	@Override
	public String getWhereClause(SubjectBean bean) {
		
		return null;
	}

}
