@WebServlet("/transactions")
public class TransactionServlet extends HttpServlet {

    private TransactionDAO dao = new TransactionDAOImpl();

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp) {
        // listar
    }

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp) {
        // crear
    }

    protected void doPut(...) {}
    protected void doDelete(...) {}
}